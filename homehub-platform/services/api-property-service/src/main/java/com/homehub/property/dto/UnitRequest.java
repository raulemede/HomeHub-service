package com.homehub.property.dto;

import com.homehub.property.domain.UnitStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

public record UnitRequest(
        @NotNull UUID propertyId,
        UUID buildingId,
        @NotBlank String unitNumber,
        String floorLabel,
        Integer bedroomCount,
        BigDecimal bathroomCount,
        @NotNull UnitStatus status
) {
}
