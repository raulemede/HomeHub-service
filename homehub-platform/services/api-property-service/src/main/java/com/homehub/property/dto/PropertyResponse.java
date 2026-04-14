package com.homehub.property.dto;

import com.homehub.property.domain.PropertyStatus;

import java.util.UUID;

public record PropertyResponse(
        UUID id,
        UUID ownerId,
        String name,
        String code,
        String addressLine1,
        String city,
        String state,
        String postalCode,
        PropertyStatus status
) {
}
