package com.homehub.property.dto;

import com.homehub.property.domain.PropertyStaffRole;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record PropertyStaffAssignmentRequest(
        @NotNull UUID propertyId,
        @NotNull UUID staffUserId,
        @NotNull PropertyStaffRole assignmentRole
) {
}
