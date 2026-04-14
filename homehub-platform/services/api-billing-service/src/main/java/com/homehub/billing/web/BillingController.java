package com.homehub.billing.web;

import com.homehub.billing.dto.CreateInvoiceRequest;
import com.homehub.billing.dto.InvoiceResponse;
import com.homehub.billing.dto.PaymentResponse;
import com.homehub.billing.dto.RegisterPaymentRequest;
import com.homehub.billing.service.BillingManagementService;
import com.homehub.common.web.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class BillingController {

    private final BillingManagementService service;

    public BillingController(BillingManagementService service) {
        this.service = service;
    }

    @PostMapping("/invoices")
    public ApiResponse<InvoiceResponse> createInvoice(@Valid @RequestBody CreateInvoiceRequest request) {
        return ApiResponse.success("Invoice created successfully", service.createInvoice(request));
    }

    @GetMapping("/invoices/tenant/{tenantId}")
    public ApiResponse<List<InvoiceResponse>> listInvoicesByTenant(@PathVariable UUID tenantId) {
        return ApiResponse.success("Invoices fetched successfully", service.listInvoicesByTenant(tenantId));
    }

    @PostMapping("/payments")
    public ApiResponse<PaymentResponse> registerPayment(@Valid @RequestBody RegisterPaymentRequest request) {
        return ApiResponse.success("Payment registered successfully", service.registerPayment(request));
    }
}
