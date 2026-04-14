package com.homehub.tenantlease.dto;

import com.homehub.tenantlease.domain.LeaseStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record LeaseResponse(
        UUID id,
        UUID tenantId,
        UUID unitId,
        LocalDate startDate,
        LocalDate endDate,
        BigDecimal monthlyRent,
        LeaseStatus status
) {
}
