package com.homehub.tenantlease.dto;

import com.homehub.tenantlease.domain.AssignmentStatus;

import java.time.LocalDate;
import java.util.UUID;

public record TenantUnitAssignmentResponse(
        UUID id,
        UUID tenantId,
        UUID unitId,
        LocalDate assignedFrom,
        LocalDate assignedTo,
        AssignmentStatus status
) {
}
