package com.homehub.tenantlease.repository;

import com.homehub.tenantlease.domain.Lease;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface LeaseRepository extends JpaRepository<Lease, UUID> {
    List<Lease> findByTenant_Id(UUID tenantId);
}
