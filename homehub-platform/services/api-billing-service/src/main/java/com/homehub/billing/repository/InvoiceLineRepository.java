package com.homehub.billing.repository;

import com.homehub.billing.domain.InvoiceLine;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface InvoiceLineRepository extends JpaRepository<InvoiceLine, UUID> {
}
