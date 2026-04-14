package com.homehub.maintenance.dto;

import com.homehub.maintenance.domain.MaintenancePriority;
import com.homehub.maintenance.domain.MaintenanceStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CreateMaintenanceRequest(
        @NotNull UUID unitId,
        @NotBlank String title,
        String description,
        @NotNull MaintenancePriority priority,
        @NotNull MaintenanceStatus status,
        UUID reportedByUserId
) {
}
