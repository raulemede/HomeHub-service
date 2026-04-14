package com.homehub.property.repository;

import com.homehub.property.domain.Building;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface BuildingRepository extends JpaRepository<Building, UUID> {
    List<Building> findByProperty_Id(UUID propertyId);
}
