package com.ayan.gateway.filter;

import com.ayan.gateway.context.TenantContext;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@Order(2)
public class ApiKeyAuthFilter extends OncePerRequestFilter {
    private static final String API_KEY_HEADER = "X-API-KEY";

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String apiKey = request.getHeader(API_KEY_HEADER);

        if(apiKey==null){
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Invalid API Key");
            return;
        }

        String tenantId = resolveTenant(apiKey);

        if (tenantId==null){
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Invalid API Key");
            return;
        }

        try {
            TenantContext.setTenantId(tenantId);
            filterChain.doFilter(request,response);
        } finally {
            TenantContext.clear();
        }
    }

    private String resolveTenant(String apiKey){
        if("secret123".equals(apiKey)){
            return "tenantA";
        }

        if("premium456".equals(apiKey)){
            return "tenantB";
        }

        return null;
    }
}
