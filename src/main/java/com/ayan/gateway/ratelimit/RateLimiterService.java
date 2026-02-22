package com.ayan.gateway.ratelimit;

import com.ayan.gateway.config.RateLimitConfig;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class RateLimiterService {
    private final Map<String, TokenBucket> buckets = new ConcurrentHashMap<>();
    private final RateLimitConfig config;

    public RateLimiterService(RateLimitConfig config){
        this.config = config;
    }

    public boolean allowRequest(String tenantId){
        TokenBucket bucket = buckets.computeIfAbsent(
                tenantId,
                id -> new TokenBucket(config.getCapacity(),config.getRefillPerSecond())
        );

        return bucket.tryConsume();
    }
}
