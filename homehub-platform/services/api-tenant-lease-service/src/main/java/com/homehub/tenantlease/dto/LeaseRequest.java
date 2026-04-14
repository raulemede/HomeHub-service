package com.homehub.tenantlease.dto;

import com.homehub.tenantlease.domain.LeaseStatus;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record LeaseRequest(
        @NotNull UUID tenantId,
        @NotNull UUID unitId,
        @NotNull LocalDate startDate,
        LocalDate endDate,
        @NotNull BigDecimal monthlyRent,
        @NotNull LeaseStatus status
) {
}
