package com.ayan.gateway.filter;

import com.ayan.gateway.context.TenantContext;
import com.ayan.gateway.ratelimit.RedisRateLimiterService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

//@Component
@Order(3)
public class RedisRateLimitFilter extends OncePerRequestFilter {
    private final RedisRateLimiterService rateLimiterService;

    public RedisRateLimitFilter(RedisRateLimiterService rateLimiterService){
        this.rateLimiterService = rateLimiterService;
    }
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String tenantId = TenantContext.getTenantId();

        if(!rateLimiterService.allowRequest(tenantId)){
            response.setStatus(429);
            response.getWriter().write("Rate limit exceeded (Redis)");
            return;
        }

        filterChain.doFilter(request, response);
    }
}
