package com.homehub.tenantlease.service;

import com.homehub.common.exception.ResourceNotFoundException;
import com.homehub.tenantlease.domain.Lease;
import com.homehub.tenantlease.domain.Tenant;
import com.homehub.tenantlease.domain.TenantUnitAssignment;
import com.homehub.tenantlease.dto.LeaseRequest;
import com.homehub.tenantlease.dto.LeaseResponse;
import com.homehub.tenantlease.dto.TenantRequest;
import com.homehub.tenantlease.dto.TenantResponse;
import com.homehub.tenantlease.dto.TenantUnitAssignmentRequest;
import com.homehub.tenantlease.dto.TenantUnitAssignmentResponse;
import com.homehub.tenantlease.repository.LeaseRepository;
import com.homehub.tenantlease.repository.TenantRepository;
import com.homehub.tenantlease.repository.TenantUnitAssignmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class TenantLeaseManagementService {

    private final TenantRepository tenantRepository;
    private final LeaseRepository leaseRepository;
    private final TenantUnitAssignmentRepository assignmentRepository;

    public TenantLeaseManagementService(TenantRepository tenantRepository,
                                        LeaseRepository leaseRepository,
                                        TenantUnitAssignmentRepository assignmentRepository) {
        this.tenantRepository = tenantRepository;
        this.leaseRepository = leaseRepository;
        this.assignmentRepository = assignmentRepository;
    }

    @Transactional
    public TenantResponse createTenant(TenantRequest request) {
        Tenant tenant = new Tenant();
        tenant.setFullName(request.fullName());
        tenant.setEmail(request.email());
        tenant.setPhone(request.phone());
        tenant.setStatus(request.status());
        tenant = tenantRepository.save(tenant);
        return new TenantResponse(tenant.getId(), tenant.getFullName(), tenant.getEmail(), tenant.getPhone(), tenant.getStatus());
    }

    @Transactional
    public LeaseResponse createLease(LeaseRequest request) {
        Tenant tenant = findTenant(request.tenantId());
        Lease lease = new Lease();
        lease.setTenant(tenant);
        lease.setUnitId(request.unitId());
        lease.setStartDate(request.startDate());
        lease.setEndDate(request.endDate());
        lease.setMonthlyRent(request.monthlyRent());
        lease.setStatus(request.status());
        lease = leaseRepository.save(lease);
        return new LeaseResponse(lease.getId(), tenant.getId(), lease.getUnitId(), lease.getStartDate(), lease.getEndDate(), lease.getMonthlyRent(), lease.getStatus());
    }

    @Transactional
    public TenantUnitAssignmentResponse assignTenantToUnit(TenantUnitAssignmentRequest request) {
        Tenant tenant = findTenant(request.tenantId());
        TenantUnitAssignment assignment = new TenantUnitAssignment();
        assignment.setTenant(tenant);
        assignment.setUnitId(request.unitId());
        assignment.setAssignedFrom(request.assignedFrom());
        assignment.setAssignedTo(request.assignedTo());
        assignment.setStatus(request.status());
        assignment = assignmentRepository.save(assignment);
        return new TenantUnitAssignmentResponse(assignment.getId(), tenant.getId(), assignment.getUnitId(), assignment.getAssignedFrom(), assignment.getAssignedTo(), assignment.getStatus());
    }

    @Transactional(readOnly = true)
    public List<LeaseResponse> listLeases(UUID tenantId) {
        return leaseRepository.findByTenant_Id(tenantId).stream()
                .map(lease -> new LeaseResponse(lease.getId(), lease.getTenant().getId(), lease.getUnitId(), lease.getStartDate(), lease.getEndDate(), lease.getMonthlyRent(), lease.getStatus()))
                .toList();
    }

    private Tenant findTenant(UUID tenantId) {
        return tenantRepository.findById(tenantId)
                .orElseThrow(() -> new ResourceNotFoundException("Tenant", tenantId));
    }
}
