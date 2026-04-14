package com.homehub.billing.dto;

import com.homehub.billing.domain.PaymentMethod;
import com.homehub.billing.domain.PaymentStatus;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record RegisterPaymentRequest(
        @NotNull UUID invoiceId,
        @NotNull LocalDate paymentDate,
        @NotNull BigDecimal amount,
        @NotNull PaymentMethod method,
        @NotNull PaymentStatus status,
        String providerReference,
        String gatewayStatus
) {
}
