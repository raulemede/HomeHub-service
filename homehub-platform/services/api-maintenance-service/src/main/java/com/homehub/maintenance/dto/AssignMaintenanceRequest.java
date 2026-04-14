package com.homehub.maintenance.dto;

import com.homehub.maintenance.domain.MaintenanceStatus;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record AssignMaintenanceRequest(@NotNull UUID requestId, @NotNull UUID assignedToUserId, @NotNull MaintenanceStatus status) {
}
