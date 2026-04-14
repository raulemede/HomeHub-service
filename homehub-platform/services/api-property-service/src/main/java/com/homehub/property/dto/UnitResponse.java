package com.homehub.property.dto;

import com.homehub.property.domain.UnitStatus;

import java.math.BigDecimal;
import java.util.UUID;

public record UnitResponse(
        UUID id,
        UUID propertyId,
        UUID buildingId,
        String unitNumber,
        String floorLabel,
        Integer bedroomCount,
        BigDecimal bathroomCount,
        UnitStatus status
) {
}
