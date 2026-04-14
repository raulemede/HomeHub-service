package com.homehub.maintenance.service;

import com.homehub.common.exception.ResourceNotFoundException;
import com.homehub.maintenance.domain.MaintenanceAssignment;
import com.homehub.maintenance.domain.MaintenanceRequest;
import com.homehub.maintenance.dto.AssignMaintenanceRequest;
import com.homehub.maintenance.dto.CreateMaintenanceRequest;
import com.homehub.maintenance.dto.MaintenanceRequestResponse;
import com.homehub.maintenance.dto.UpdateMaintenanceStatusRequest;
import com.homehub.maintenance.repository.MaintenanceAssignmentRepository;
import com.homehub.maintenance.repository.MaintenanceRequestRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class MaintenanceManagementService {

    private final MaintenanceRequestRepository requestRepository;
    private final MaintenanceAssignmentRepository assignmentRepository;

    public MaintenanceManagementService(MaintenanceRequestRepository requestRepository,
                                        MaintenanceAssignmentRepository assignmentRepository) {
        this.requestRepository = requestRepository;
        this.assignmentRepository = assignmentRepository;
    }

    @Transactional
    public MaintenanceRequestResponse createRequest(CreateMaintenanceRequest request) {
        MaintenanceRequest entity = new MaintenanceRequest();
        entity.setUnitId(request.unitId());
        entity.setTitle(request.title());
        entity.setDescription(request.description());
        entity.setPriority(request.priority());
        entity.setStatus(request.status());
        entity.setReportedByUserId(request.reportedByUserId());
        entity = requestRepository.save(entity);
        return toResponse(entity);
    }

    @Transactional
    public MaintenanceRequestResponse assignRequest(AssignMaintenanceRequest request) {
        MaintenanceRequest entity = findRequest(request.requestId());
        entity.setStatus(request.status());
        requestRepository.save(entity);

        MaintenanceAssignment assignment = new MaintenanceAssignment();
        assignment.setRequest(entity);
        assignment.setAssignedToUserId(request.assignedToUserId());
        assignment.setStatus(request.status());
        assignmentRepository.save(assignment);

        return toResponse(entity);
    }

    @Transactional
    public MaintenanceRequestResponse updateStatus(UUID requestId, UpdateMaintenanceStatusRequest request) {
        MaintenanceRequest entity = findRequest(requestId);
        entity.setStatus(request.status());
        return toResponse(requestRepository.save(entity));
    }

    @Transactional(readOnly = true)
    public List<MaintenanceRequestResponse> listByUnit(UUID unitId) {
        return requestRepository.findByUnitId(unitId).stream().map(this::toResponse).toList();
    }

    private MaintenanceRequest findRequest(UUID requestId) {
        return requestRepository.findById(requestId)
                .orElseThrow(() -> new ResourceNotFoundException("MaintenanceRequest", requestId));
    }

    private MaintenanceRequestResponse toResponse(MaintenanceRequest entity) {
        return new MaintenanceRequestResponse(entity.getId(), entity.getUnitId(), entity.getTitle(), entity.getDescription(), entity.getPriority(), entity.getStatus(), entity.getReportedByUserId());
    }
}
