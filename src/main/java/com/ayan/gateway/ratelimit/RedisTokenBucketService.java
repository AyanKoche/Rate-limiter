package com.ayan.gateway.ratelimit;

import org.springframework.core.io.ClassPathResource;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class RedisTokenBucketService {
    private final StringRedisTemplate redisTemplate;
    private final DefaultRedisScript<Long> script;

    private static final long CAPACITY = 10;
    private static final long REFILL_RATE = 1;

    public RedisTokenBucketService(StringRedisTemplate redisTemplate){
        this.redisTemplate = redisTemplate;

        script = new DefaultRedisScript<>();
        script.setLocation(new ClassPathResource("scripts/token_bucket.lua"));
        script.setResultType(Long.class);
    }

    public boolean allowRequest(String tenantId){
        String key = "rate_limit:"+tenantId;

        long now = System.currentTimeMillis()/1000;
        Long result = redisTemplate.execute(
                script,
                Collections.singletonList(key),
                String.valueOf(CAPACITY),
                String.valueOf(REFILL_RATE),
                String.valueOf(now),
                "1"
        );

        return result!=null && result==1;
    }

}
