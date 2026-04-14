package com.homehub.property.repository;

import com.homehub.property.domain.PropertyStaffAssignment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface PropertyStaffAssignmentRepository extends JpaRepository<PropertyStaffAssignment, UUID> {
    List<PropertyStaffAssignment> findByProperty_Id(UUID propertyId);
}
