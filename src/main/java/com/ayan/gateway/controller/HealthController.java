package com.ayan.gateway.controller;

import com.ayan.gateway.context.TenantContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/health")
    public String health(){
        String tenant  = TenantContext.getTenantId();
        return "Gateway running for tenant: "+ tenant;
    }
}
