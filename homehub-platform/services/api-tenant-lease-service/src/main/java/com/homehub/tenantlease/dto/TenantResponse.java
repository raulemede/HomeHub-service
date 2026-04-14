package com.homehub.tenantlease.dto;

import com.homehub.tenantlease.domain.TenantStatus;

import java.util.UUID;

public record TenantResponse(UUID id, String fullName, String email, String phone, TenantStatus status) {
}
