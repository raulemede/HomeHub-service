package com.homehub.maintenance.repository;

import com.homehub.maintenance.domain.MaintenanceComment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MaintenanceCommentRepository extends JpaRepository<MaintenanceComment, UUID> {
}
