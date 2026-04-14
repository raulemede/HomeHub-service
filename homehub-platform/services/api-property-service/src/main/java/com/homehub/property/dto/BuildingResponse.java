package com.homehub.property.dto;

import java.util.UUID;

public record BuildingResponse(UUID id, UUID propertyId, String name, String code) {
}
