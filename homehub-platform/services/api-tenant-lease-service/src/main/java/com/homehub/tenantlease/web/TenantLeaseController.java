package com.homehub.tenantlease.web;

import com.homehub.common.web.ApiResponse;
import com.homehub.tenantlease.dto.LeaseRequest;
import com.homehub.tenantlease.dto.LeaseResponse;
import com.homehub.tenantlease.dto.TenantRequest;
import com.homehub.tenantlease.dto.TenantResponse;
import com.homehub.tenantlease.dto.TenantUnitAssignmentRequest;
import com.homehub.tenantlease.dto.TenantUnitAssignmentResponse;
import com.homehub.tenantlease.service.TenantLeaseManagementService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class TenantLeaseController {

    private final TenantLeaseManagementService service;

    public TenantLeaseController(TenantLeaseManagementService service) {
        this.service = service;
    }

    @PostMapping("/tenants")
    public ApiResponse<TenantResponse> createTenant(@Valid @RequestBody TenantRequest request) {
        return ApiResponse.success("Tenant created successfully", service.createTenant(request));
    }

    @PostMapping("/leases")
    public ApiResponse<LeaseResponse> createLease(@Valid @RequestBody LeaseRequest request) {
        return ApiResponse.success("Lease created successfully", service.createLease(request));
    }

    @GetMapping("/leases")
    public ApiResponse<List<LeaseResponse>> listLeases(@RequestParam UUID tenantId) {
        return ApiResponse.success("Leases fetched successfully", service.listLeases(tenantId));
    }

    @PostMapping("/tenant-unit-assignments")
    public ApiResponse<TenantUnitAssignmentResponse> assignTenant(@Valid @RequestBody TenantUnitAssignmentRequest request) {
        return ApiResponse.success("Tenant assigned to unit successfully", service.assignTenantToUnit(request));
    }
}
