package com.homehub.property.service;

import com.homehub.common.exception.ResourceNotFoundException;
import com.homehub.property.domain.Building;
import com.homehub.property.domain.Owner;
import com.homehub.property.domain.Property;
import com.homehub.property.domain.PropertyStaffAssignment;
import com.homehub.property.domain.Unit;
import com.homehub.property.dto.BuildingRequest;
import com.homehub.property.dto.BuildingResponse;
import com.homehub.property.dto.OwnerRequest;
import com.homehub.property.dto.OwnerResponse;
import com.homehub.property.dto.PropertyRequest;
import com.homehub.property.dto.PropertyResponse;
import com.homehub.property.dto.PropertyStaffAssignmentRequest;
import com.homehub.property.dto.PropertyStaffAssignmentResponse;
import com.homehub.property.dto.UnitRequest;
import com.homehub.property.dto.UnitResponse;
import com.homehub.property.mapper.PropertyManagementMapper;
import com.homehub.property.repository.BuildingRepository;
import com.homehub.property.repository.OwnerRepository;
import com.homehub.property.repository.PropertyRepository;
import com.homehub.property.repository.PropertyStaffAssignmentRepository;
import com.homehub.property.repository.UnitRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class PropertyManagementService {

    private final OwnerRepository ownerRepository;
    private final PropertyRepository propertyRepository;
    private final BuildingRepository buildingRepository;
    private final UnitRepository unitRepository;
    private final PropertyStaffAssignmentRepository assignmentRepository;
    private final PropertyManagementMapper mapper;

    public PropertyManagementService(OwnerRepository ownerRepository,
                                     PropertyRepository propertyRepository,
                                     BuildingRepository buildingRepository,
                                     UnitRepository unitRepository,
                                     PropertyStaffAssignmentRepository assignmentRepository,
                                     PropertyManagementMapper mapper) {
        this.ownerRepository = ownerRepository;
        this.propertyRepository = propertyRepository;
        this.buildingRepository = buildingRepository;
        this.unitRepository = unitRepository;
        this.assignmentRepository = assignmentRepository;
        this.mapper = mapper;
    }

    @Transactional
    public OwnerResponse createOwner(OwnerRequest request) {
        Owner owner = new Owner();
        owner.setName(request.name());
        owner.setEmail(request.email());
        owner.setPhone(request.phone());
        return mapper.toResponse(ownerRepository.save(owner));
    }

    @Transactional(readOnly = true)
    public List<OwnerResponse> listOwners() {
        return ownerRepository.findAll().stream().map(mapper::toResponse).toList();
    }

    @Transactional
    public PropertyResponse createProperty(PropertyRequest request) {
        Owner owner = ownerRepository.findById(request.ownerId())
                .orElseThrow(() -> new ResourceNotFoundException("Owner", request.ownerId()));
        Property property = new Property();
        applyProperty(property, request, owner);
        return mapper.toResponse(propertyRepository.save(property));
    }

    @Transactional
    public PropertyResponse updateProperty(UUID propertyId, PropertyRequest request) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property", propertyId));
        Owner owner = ownerRepository.findById(request.ownerId())
                .orElseThrow(() -> new ResourceNotFoundException("Owner", request.ownerId()));
        applyProperty(property, request, owner);
        return mapper.toResponse(propertyRepository.save(property));
    }

    @Transactional(readOnly = true)
    public PropertyResponse getProperty(UUID propertyId) {
        return mapper.toResponse(propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property", propertyId)));
    }

    @Transactional(readOnly = true)
    public List<PropertyResponse> listProperties() {
        return propertyRepository.findAll().stream().map(mapper::toResponse).toList();
    }

    @Transactional
    public void deleteProperty(UUID propertyId) {
        propertyRepository.delete(propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property", propertyId)));
    }

    @Transactional
    public BuildingResponse createBuilding(BuildingRequest request) {
        Property property = requireProperty(request.propertyId());
        Building building = new Building();
        building.setProperty(property);
        building.setName(request.name());
        building.setCode(request.code());
        return mapper.toResponse(buildingRepository.save(building));
    }

    @Transactional(readOnly = true)
    public List<BuildingResponse> listBuildings(UUID propertyId) {
        return buildingRepository.findByProperty_Id(propertyId).stream().map(mapper::toResponse).toList();
    }

    @Transactional
    public UnitResponse createUnit(UnitRequest request) {
        Property property = requireProperty(request.propertyId());
        Unit unit = new Unit();
        unit.setProperty(property);
        unit.setBuilding(request.buildingId() != null ? requireBuilding(request.buildingId()) : null);
        unit.setUnitNumber(request.unitNumber());
        unit.setFloorLabel(request.floorLabel());
        unit.setBedroomCount(request.bedroomCount());
        unit.setBathroomCount(request.bathroomCount());
        unit.setStatus(request.status());
        return mapper.toResponse(unitRepository.save(unit));
    }

    @Transactional(readOnly = true)
    public List<UnitResponse> listUnits(UUID propertyId) {
        return unitRepository.findByProperty_Id(propertyId).stream().map(mapper::toResponse).toList();
    }

    @Transactional
    public PropertyStaffAssignmentResponse assignStaff(PropertyStaffAssignmentRequest request) {
        PropertyStaffAssignment assignment = new PropertyStaffAssignment();
        assignment.setProperty(requireProperty(request.propertyId()));
        assignment.setStaffUserId(request.staffUserId());
        assignment.setAssignmentRole(request.assignmentRole());
        return mapper.toResponse(assignmentRepository.save(assignment));
    }

    @Transactional(readOnly = true)
    public List<PropertyStaffAssignmentResponse> listAssignments(UUID propertyId) {
        return assignmentRepository.findByProperty_Id(propertyId).stream().map(mapper::toResponse).toList();
    }

    private void applyProperty(Property property, PropertyRequest request, Owner owner) {
        property.setOwner(owner);
        property.setName(request.name());
        property.setCode(request.code());
        property.setAddressLine1(request.addressLine1());
        property.setCity(request.city());
        property.setState(request.state());
        property.setPostalCode(request.postalCode());
        property.setStatus(request.status());
    }

    private Property requireProperty(UUID propertyId) {
        return propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property", propertyId));
    }

    private Building requireBuilding(UUID buildingId) {
        return buildingRepository.findById(buildingId)
                .orElseThrow(() -> new ResourceNotFoundException("Building", buildingId));
    }
}
