package com.homehub.property.mapper;

import com.homehub.property.domain.Building;
import com.homehub.property.domain.Owner;
import com.homehub.property.domain.Property;
import com.homehub.property.domain.PropertyStaffAssignment;
import com.homehub.property.domain.Unit;
import com.homehub.property.dto.BuildingResponse;
import com.homehub.property.dto.OwnerResponse;
import com.homehub.property.dto.PropertyResponse;
import com.homehub.property.dto.PropertyStaffAssignmentResponse;
import com.homehub.property.dto.UnitResponse;
import org.springframework.stereotype.Component;

@Component
public class PropertyManagementMapper {

    public OwnerResponse toResponse(Owner owner) {
        return new OwnerResponse(owner.getId(), owner.getName(), owner.getEmail(), owner.getPhone());
    }

    public PropertyResponse toResponse(Property property) {
        return new PropertyResponse(
                property.getId(),
                property.getOwner().getId(),
                property.getName(),
                property.getCode(),
                property.getAddressLine1(),
                property.getCity(),
                property.getState(),
                property.getPostalCode(),
                property.getStatus()
        );
    }

    public BuildingResponse toResponse(Building building) {
        return new BuildingResponse(building.getId(), building.getProperty().getId(), building.getName(), building.getCode());
    }

    public UnitResponse toResponse(Unit unit) {
        return new UnitResponse(
                unit.getId(),
                unit.getProperty().getId(),
                unit.getBuilding() != null ? unit.getBuilding().getId() : null,
                unit.getUnitNumber(),
                unit.getFloorLabel(),
                unit.getBedroomCount(),
                unit.getBathroomCount(),
                unit.getStatus()
        );
    }

    public PropertyStaffAssignmentResponse toResponse(PropertyStaffAssignment assignment) {
        return new PropertyStaffAssignmentResponse(
                assignment.getId(),
                assignment.getProperty().getId(),
                assignment.getStaffUserId(),
                assignment.getAssignmentRole()
        );
    }
}
