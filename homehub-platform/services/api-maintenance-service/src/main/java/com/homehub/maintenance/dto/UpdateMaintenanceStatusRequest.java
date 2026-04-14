package com.homehub.maintenance.dto;

import com.homehub.maintenance.domain.MaintenanceStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateMaintenanceStatusRequest(@NotNull MaintenanceStatus status) {
}
