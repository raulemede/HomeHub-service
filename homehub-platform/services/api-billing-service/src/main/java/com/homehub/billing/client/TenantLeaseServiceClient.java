package com.homehub.billing.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@FeignClient(name = "api-tenant-lease-service")
public interface TenantLeaseServiceClient {

    @GetMapping("/api/leases")
    Map<String, List<Map<String, Object>>> listLeases(@RequestParam UUID tenantId);
}
