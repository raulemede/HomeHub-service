package com.homehub.property.repository;

import com.homehub.property.domain.Unit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface UnitRepository extends JpaRepository<Unit, UUID> {
    List<Unit> findByProperty_Id(UUID propertyId);
}
