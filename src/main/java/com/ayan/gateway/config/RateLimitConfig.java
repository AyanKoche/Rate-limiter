package com.ayan.gateway.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "rate-limit")
public class RateLimitConfig {
    private long capacity;
    private long refillPerSecond;

    public long getCapacity(){
        return capacity;
    }

    public void setCapacity(long capacity) {
        this.capacity = capacity;
    }

    public void setRefillPerSecond(long refillPerSecond) {
        this.refillPerSecond = refillPerSecond;
    }

    public long getRefillPerSecond(){
        return refillPerSecond;
    }
}
