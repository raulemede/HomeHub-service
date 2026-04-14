package com.homehub.tenantlease.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@FeignClient(name = "api-property-service")
public interface PropertyServiceClient {

    @GetMapping("/api/units")
    Map<String, List<Map<String, Object>>> listUnits(@RequestParam UUID propertyId);
}
