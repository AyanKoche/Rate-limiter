package com.ayan.gateway.filter;

import com.ayan.gateway.context.TenantContext;
import com.ayan.gateway.ratelimit.RedisTokenBucketService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@Order(3)
public class RedisTokenBucketFilter extends OncePerRequestFilter {
    private final RedisTokenBucketService tokenBucketService;

    public RedisTokenBucketFilter(RedisTokenBucketService tokenBucketService){
        this.tokenBucketService = tokenBucketService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String tenantId = TenantContext.getTenantId();

        if(!tokenBucketService.allowRequest(tenantId)){
            response.setStatus(429);
            response.getWriter().write("Rate limit exceeded (Token Bucket)");
            return;
        }

        filterChain.doFilter(request,response);
    }
}
