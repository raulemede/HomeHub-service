package com.homehub.billing.service;

import com.homehub.billing.domain.Invoice;
import com.homehub.billing.domain.InvoiceLine;
import com.homehub.billing.domain.Payment;
import com.homehub.billing.domain.PaymentTransaction;
import com.homehub.billing.dto.CreateInvoiceRequest;
import com.homehub.billing.dto.InvoiceLineRequest;
import com.homehub.billing.dto.InvoiceResponse;
import com.homehub.billing.dto.PaymentResponse;
import com.homehub.billing.dto.RegisterPaymentRequest;
import com.homehub.billing.repository.InvoiceLineRepository;
import com.homehub.billing.repository.InvoiceRepository;
import com.homehub.billing.repository.PaymentRepository;
import com.homehub.billing.repository.PaymentTransactionRepository;
import com.homehub.common.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class BillingManagementService {

    private final InvoiceRepository invoiceRepository;
    private final InvoiceLineRepository invoiceLineRepository;
    private final PaymentRepository paymentRepository;
    private final PaymentTransactionRepository transactionRepository;

    public BillingManagementService(InvoiceRepository invoiceRepository,
                                    InvoiceLineRepository invoiceLineRepository,
                                    PaymentRepository paymentRepository,
                                    PaymentTransactionRepository transactionRepository) {
        this.invoiceRepository = invoiceRepository;
        this.invoiceLineRepository = invoiceLineRepository;
        this.paymentRepository = paymentRepository;
        this.transactionRepository = transactionRepository;
    }

    @Transactional
    public InvoiceResponse createInvoice(CreateInvoiceRequest request) {
        BigDecimal total = request.lines().stream().map(InvoiceLineRequest::amount).reduce(BigDecimal.ZERO, BigDecimal::add);
        Invoice invoice = new Invoice();
        invoice.setTenantId(request.tenantId());
        invoice.setInvoiceDate(request.invoiceDate());
        invoice.setDueDate(request.dueDate());
        invoice.setStatus(request.status());
        invoice.setTotalAmount(total);
        invoice = invoiceRepository.save(invoice);

        Invoice persistedInvoice = invoice;
        request.lines().forEach(lineRequest -> {
            InvoiceLine line = new InvoiceLine();
            line.setInvoice(persistedInvoice);
            line.setDescription(lineRequest.description());
            line.setAmount(lineRequest.amount());
            invoiceLineRepository.save(line);
        });

        return new InvoiceResponse(invoice.getId(), invoice.getTenantId(), invoice.getInvoiceDate(), invoice.getDueDate(), invoice.getStatus(), invoice.getTotalAmount(), request.lines());
    }

    @Transactional(readOnly = true)
    public List<InvoiceResponse> listInvoicesByTenant(UUID tenantId) {
        return invoiceRepository.findByTenantId(tenantId).stream()
                .map(invoice -> new InvoiceResponse(invoice.getId(), invoice.getTenantId(), invoice.getInvoiceDate(), invoice.getDueDate(), invoice.getStatus(), invoice.getTotalAmount(), List.of()))
                .toList();
    }

    @Transactional
    public PaymentResponse registerPayment(RegisterPaymentRequest request) {
        Invoice invoice = invoiceRepository.findById(request.invoiceId())
                .orElseThrow(() -> new ResourceNotFoundException("Invoice", request.invoiceId()));

        Payment payment = new Payment();
        payment.setInvoice(invoice);
        payment.setPaymentDate(request.paymentDate());
        payment.setAmount(request.amount());
        payment.setMethod(request.method());
        payment.setStatus(request.status());
        payment = paymentRepository.save(payment);

        PaymentTransaction transaction = new PaymentTransaction();
        transaction.setPayment(payment);
        transaction.setProviderReference(request.providerReference());
        transaction.setGatewayStatus(request.gatewayStatus() != null ? request.gatewayStatus() : request.status().name());
        transactionRepository.save(transaction);

        return new PaymentResponse(payment.getId(), invoice.getId(), payment.getPaymentDate(), payment.getAmount(), payment.getMethod(), payment.getStatus(), transaction.getProviderReference(), transaction.getGatewayStatus());
    }
}
