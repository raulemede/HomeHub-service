package com.homehub.billing.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record InvoiceLineRequest(@NotBlank String description, @NotNull BigDecimal amount) {
}
