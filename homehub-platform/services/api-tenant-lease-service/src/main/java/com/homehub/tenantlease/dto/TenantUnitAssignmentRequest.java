package com.homehub.tenantlease.dto;

import com.homehub.tenantlease.domain.AssignmentStatus;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.UUID;

public record TenantUnitAssignmentRequest(
        @NotNull UUID tenantId,
        @NotNull UUID unitId,
        @NotNull LocalDate assignedFrom,
        LocalDate assignedTo,
        @NotNull AssignmentStatus status
) {
}
