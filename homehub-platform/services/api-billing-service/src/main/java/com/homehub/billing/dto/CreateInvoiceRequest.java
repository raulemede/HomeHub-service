package com.homehub.billing.dto;

import com.homehub.billing.domain.InvoiceStatus;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record CreateInvoiceRequest(
        @NotNull UUID tenantId,
        @NotNull LocalDate invoiceDate,
        @NotNull LocalDate dueDate,
        @NotNull InvoiceStatus status,
        @Valid @NotEmpty List<InvoiceLineRequest> lines
) {
}
