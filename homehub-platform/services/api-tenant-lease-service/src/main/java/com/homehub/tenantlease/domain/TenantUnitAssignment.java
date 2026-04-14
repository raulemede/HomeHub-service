package com.homehub.tenantlease.domain;

import com.homehub.common.web.AuditBaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "tenant_unit_assignments")
public class TenantUnitAssignment extends AuditBaseEntity {

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tenant_id")
    private Tenant tenant;
    private UUID unitId;
    private LocalDate assignedFrom;
    private LocalDate assignedTo;
    @Enumerated(EnumType.STRING)
    private AssignmentStatus status;

    public UUID getId() { return id; }
    public Tenant getTenant() { return tenant; }
    public void setTenant(Tenant tenant) { this.tenant = tenant; }
    public UUID getUnitId() { return unitId; }
    public void setUnitId(UUID unitId) { this.unitId = unitId; }
    public LocalDate getAssignedFrom() { return assignedFrom; }
    public void setAssignedFrom(LocalDate assignedFrom) { this.assignedFrom = assignedFrom; }
    public LocalDate getAssignedTo() { return assignedTo; }
    public void setAssignedTo(LocalDate assignedTo) { this.assignedTo = assignedTo; }
    public AssignmentStatus getStatus() { return status; }
    public void setStatus(AssignmentStatus status) { this.status = status; }
}
