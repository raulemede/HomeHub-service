package com.homehub.billing.dto;

import com.homehub.billing.domain.InvoiceStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record InvoiceResponse(
        UUID id,
        UUID tenantId,
        LocalDate invoiceDate,
        LocalDate dueDate,
        InvoiceStatus status,
        BigDecimal totalAmount,
        List<InvoiceLineRequest> lines
) {
}
