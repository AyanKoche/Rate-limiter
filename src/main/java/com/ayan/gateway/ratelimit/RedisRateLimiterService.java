package com.ayan.gateway.ratelimit;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class RedisRateLimiterService {
    private final StringRedisTemplate redisTemplate;

    private static final int LIMIT = 10;
    private static final Duration WINDOW = Duration.ofSeconds(10);

    public RedisRateLimiterService(StringRedisTemplate redisTemplate){
        this.redisTemplate = redisTemplate;
    }

    public boolean allowRequest(String tenantId){
        String key = "rate_limit:"+tenantId;

        Long count = redisTemplate.opsForValue().increment(key);

        if(count ==1){
            redisTemplate.expire(key,WINDOW);
        }

        return count<=LIMIT;
    }
}
