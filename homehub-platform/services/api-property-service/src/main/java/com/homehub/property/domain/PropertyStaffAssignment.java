package com.homehub.property.domain;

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

import java.util.UUID;

@Entity
@Table(name = "property_staff_assignments")
public class PropertyStaffAssignment extends AuditBaseEntity {

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "property_id")
    private Property property;

    private UUID staffUserId;

    @Enumerated(EnumType.STRING)
    private PropertyStaffRole assignmentRole;

    public UUID getId() {
        return id;
    }

    public Property getProperty() {
        return property;
    }

    public void setProperty(Property property) {
        this.property = property;
    }

    public UUID getStaffUserId() {
        return staffUserId;
    }

    public void setStaffUserId(UUID staffUserId) {
        this.staffUserId = staffUserId;
    }

    public PropertyStaffRole getAssignmentRole() {
        return assignmentRole;
    }

    public void setAssignmentRole(PropertyStaffRole assignmentRole) {
        this.assignmentRole = assignmentRole;
    }
}
