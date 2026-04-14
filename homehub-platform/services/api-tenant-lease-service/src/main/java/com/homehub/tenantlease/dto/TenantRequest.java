package com.homehub.tenantlease.dto;

import com.homehub.tenantlease.domain.TenantStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TenantRequest(@NotBlank String fullName, String email, String phone, @NotNull TenantStatus status) {
}
