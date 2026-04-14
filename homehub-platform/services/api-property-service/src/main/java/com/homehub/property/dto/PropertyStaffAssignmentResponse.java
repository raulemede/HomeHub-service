package com.homehub.property.dto;

import com.homehub.property.domain.PropertyStaffRole;

import java.util.UUID;

public record PropertyStaffAssignmentResponse(
        UUID id,
        UUID propertyId,
        UUID staffUserId,
        PropertyStaffRole assignmentRole
) {
}
