package com.homehub.maintenance.web;

import com.homehub.common.web.ApiResponse;
import com.homehub.maintenance.dto.AssignMaintenanceRequest;
import com.homehub.maintenance.dto.CreateMaintenanceRequest;
import com.homehub.maintenance.dto.MaintenanceRequestResponse;
import com.homehub.maintenance.dto.UpdateMaintenanceStatusRequest;
import com.homehub.maintenance.service.MaintenanceManagementService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/maintenance-requests")
public class MaintenanceController {

    private final MaintenanceManagementService service;

    public MaintenanceController(MaintenanceManagementService service) {
        this.service = service;
    }

    @PostMapping
    public ApiResponse<MaintenanceRequestResponse> create(@Valid @RequestBody CreateMaintenanceRequest request) {
        return ApiResponse.success("Maintenance request created successfully", service.createRequest(request));
    }

    @PostMapping("/assign")
    public ApiResponse<MaintenanceRequestResponse> assign(@Valid @RequestBody AssignMaintenanceRequest request) {
        return ApiResponse.success("Maintenance request assigned successfully", service.assignRequest(request));
    }

    @PatchMapping("/{requestId}/status")
    public ApiResponse<MaintenanceRequestResponse> updateStatus(@PathVariable UUID requestId, @Valid @RequestBody UpdateMaintenanceStatusRequest request) {
        return ApiResponse.success("Maintenance request status updated successfully", service.updateStatus(requestId, request));
    }

    @GetMapping
    public ApiResponse<List<MaintenanceRequestResponse>> listByUnit(@RequestParam UUID unitId) {
        return ApiResponse.success("Maintenance requests fetched successfully", service.listByUnit(unitId));
    }
}
