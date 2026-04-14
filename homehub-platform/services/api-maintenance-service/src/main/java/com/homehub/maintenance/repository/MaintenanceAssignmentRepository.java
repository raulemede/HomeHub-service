package com.homehub.maintenance.repository;

import com.homehub.maintenance.domain.MaintenanceAssignment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MaintenanceAssignmentRepository extends JpaRepository<MaintenanceAssignment, UUID> {
}
