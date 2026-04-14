package com.homehub.billing.dto;

import com.homehub.billing.domain.PaymentMethod;
import com.homehub.billing.domain.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record PaymentResponse(
        UUID id,
        UUID invoiceId,
        LocalDate paymentDate,
        BigDecimal amount,
        PaymentMethod method,
        PaymentStatus status,
        String providerReference,
        String gatewayStatus
) {
}
