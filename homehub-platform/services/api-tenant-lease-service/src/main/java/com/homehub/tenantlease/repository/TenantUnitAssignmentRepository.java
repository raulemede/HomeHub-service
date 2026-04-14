package com.homehub.tenantlease.repository;

import com.homehub.tenantlease.domain.TenantUnitAssignment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TenantUnitAssignmentRepository extends JpaRepository<TenantUnitAssignment, UUID> {
    List<TenantUnitAssignment> findByTenant_Id(UUID tenantId);
}
