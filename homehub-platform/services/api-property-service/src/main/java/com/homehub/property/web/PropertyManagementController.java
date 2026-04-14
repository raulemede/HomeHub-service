package com.homehub.property.web;

import com.homehub.common.web.ApiResponse;
import com.homehub.property.dto.BuildingRequest;
import com.homehub.property.dto.BuildingResponse;
import com.homehub.property.dto.OwnerRequest;
import com.homehub.property.dto.OwnerResponse;
import com.homehub.property.dto.PropertyRequest;
import com.homehub.property.dto.PropertyResponse;
import com.homehub.property.dto.PropertyStaffAssignmentRequest;
import com.homehub.property.dto.PropertyStaffAssignmentResponse;
import com.homehub.property.dto.UnitRequest;
import com.homehub.property.dto.UnitResponse;
import com.homehub.property.service.PropertyManagementService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class PropertyManagementController {

    private final PropertyManagementService service;

    public PropertyManagementController(PropertyManagementService service) {
        this.service = service;
    }

    @PostMapping("/owners")
    public ApiResponse<OwnerResponse> createOwner(@Valid @RequestBody OwnerRequest request) {
        return ApiResponse.success("Owner created successfully", service.createOwner(request));
    }

    @GetMapping("/owners")
    public ApiResponse<List<OwnerResponse>> listOwners() {
        return ApiResponse.success("Owners fetched successfully", service.listOwners());
    }

    @PostMapping("/properties")
    public ApiResponse<PropertyResponse> createProperty(@Valid @RequestBody PropertyRequest request) {
        return ApiResponse.success("Property created successfully", service.createProperty(request));
    }

    @GetMapping("/properties")
    public ApiResponse<List<PropertyResponse>> listProperties() {
        return ApiResponse.success("Properties fetched successfully", service.listProperties());
    }

    @GetMapping("/properties/{propertyId}")
    public ApiResponse<PropertyResponse> getProperty(@PathVariable UUID propertyId) {
        return ApiResponse.success("Property fetched successfully", service.getProperty(propertyId));
    }

    @PutMapping("/properties/{propertyId}")
    public ApiResponse<PropertyResponse> updateProperty(@PathVariable UUID propertyId, @Valid @RequestBody PropertyRequest request) {
        return ApiResponse.success("Property updated successfully", service.updateProperty(propertyId, request));
    }

    @DeleteMapping("/properties/{propertyId}")
    public ApiResponse<Void> deleteProperty(@PathVariable UUID propertyId) {
        service.deleteProperty(propertyId);
        return ApiResponse.success("Property deleted successfully", null);
    }

    @PostMapping("/buildings")
    public ApiResponse<BuildingResponse> createBuilding(@Valid @RequestBody BuildingRequest request) {
        return ApiResponse.success("Building created successfully", service.createBuilding(request));
    }

    @GetMapping("/buildings")
    public ApiResponse<List<BuildingResponse>> listBuildings(@RequestParam UUID propertyId) {
        return ApiResponse.success("Buildings fetched successfully", service.listBuildings(propertyId));
    }

    @PostMapping("/units")
    public ApiResponse<UnitResponse> createUnit(@Valid @RequestBody UnitRequest request) {
        return ApiResponse.success("Unit created successfully", service.createUnit(request));
    }

    @GetMapping("/units")
    public ApiResponse<List<UnitResponse>> listUnits(@RequestParam UUID propertyId) {
        return ApiResponse.success("Units fetched successfully", service.listUnits(propertyId));
    }

    @PostMapping("/staff-assignments")
    public ApiResponse<PropertyStaffAssignmentResponse> assignStaff(@Valid @RequestBody PropertyStaffAssignmentRequest request) {
        return ApiResponse.success("Staff assigned successfully", service.assignStaff(request));
    }

    @GetMapping("/staff-assignments")
    public ApiResponse<List<PropertyStaffAssignmentResponse>> listAssignments(@RequestParam UUID propertyId) {
        return ApiResponse.success("Assignments fetched successfully", service.listAssignments(propertyId));
    }
}
