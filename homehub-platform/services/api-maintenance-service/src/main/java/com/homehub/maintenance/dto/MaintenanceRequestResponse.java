package com.homehub.maintenance.dto;

import com.homehub.maintenance.domain.MaintenancePriority;
import com.homehub.maintenance.domain.MaintenanceStatus;

import java.util.UUID;

public record MaintenanceRequestResponse(
        UUID id,
        UUID unitId,
        String title,
        String description,
        MaintenancePriority priority,
        MaintenanceStatus status,
        UUID reportedByUserId
) {
}
