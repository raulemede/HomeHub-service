package com.homehub.maintenance.domain;

import com.homehub.common.web.AuditBaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Table(name = "maintenance_requests")
public class MaintenanceRequest extends AuditBaseEntity {
    @Id @GeneratedValue @UuidGenerator
    private UUID id;
    private UUID unitId;
    private String title;
    private String description;
    @Enumerated(EnumType.STRING)
    private MaintenancePriority priority;
    @Enumerated(EnumType.STRING)
    private MaintenanceStatus status;
    private UUID reportedByUserId;
    public UUID getId() { return id; }
    public UUID getUnitId() { return unitId; }
    public void setUnitId(UUID unitId) { this.unitId = unitId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public MaintenancePriority getPriority() { return priority; }
    public void setPriority(MaintenancePriority priority) { this.priority = priority; }
    public MaintenanceStatus getStatus() { return status; }
    public void setStatus(MaintenanceStatus status) { this.status = status; }
    public UUID getReportedByUserId() { return reportedByUserId; }
    public void setReportedByUserId(UUID reportedByUserId) { this.reportedByUserId = reportedByUserId; }
}
