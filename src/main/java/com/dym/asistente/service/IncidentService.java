package com.dym.asistente.service;

import com.dym.asistente.dto.IncidentRequest;
import com.dym.asistente.dto.IncidentResponse;
import com.dym.asistente.dto.ReviewRequest;
import com.dym.asistente.entity.Employee;
import com.dym.asistente.entity.Incident;
import com.dym.asistente.exception.ResourceNotFoundException;
import com.dym.asistente.repository.IncidentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class IncidentService {

    private final IncidentRepository incidentRepository;
    private final EmployeeService employeeService;

    public List<IncidentResponse> getAll() {
        return incidentRepository.findAll().stream().map(this::toResponse).toList();
    }

    public List<IncidentResponse> getPending() {
        return incidentRepository.findByStatus("PENDING").stream().map(this::toResponse).toList();
    }

    public List<IncidentResponse> getMine() {
        return incidentRepository.findByEmployee(currentEmployee()).stream().map(this::toResponse).toList();
    }

    public IncidentResponse create(IncidentRequest req) {
        Incident incident = Incident.builder()
                .employee(currentEmployee())
                .type(req.getType())
                .startDate(req.getStartDate())
                .endDate(req.getEndDate())
                .reason(req.getReason())
                .build();
        return toResponse(incidentRepository.save(incident));
    }

    public IncidentResponse approve(Long id, ReviewRequest req) {
        Incident i = find(id);
        i.setStatus("APPROVED");
        i.setReviewerNotes(req != null ? req.getNotes() : null);
        i.setReviewedAt(LocalDateTime.now());
        return toResponse(incidentRepository.save(i));
    }

    public IncidentResponse reject(Long id, ReviewRequest req) {
        Incident i = find(id);
        i.setStatus("REJECTED");
        i.setReviewerNotes(req != null ? req.getNotes() : null);
        i.setReviewedAt(LocalDateTime.now());
        return toResponse(incidentRepository.save(i));
    }

    private Incident find(Long id) {
        return incidentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Incidente no encontrado: " + id));
    }

    private Employee currentEmployee() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return employeeService.findByEmail(email);
    }

    public IncidentResponse toResponse(Incident i) {
        IncidentResponse r = new IncidentResponse();
        r.setId(i.getId());
        r.setEmployeeId(i.getEmployee().getId());
        r.setEmployeeName(i.getEmployee().getFirstName() + " " + i.getEmployee().getLastName());
        r.setEmployeeCode(i.getEmployee().getEmployeeCode());
        r.setDepartment(i.getEmployee().getDepartment());
        r.setType(i.getType());
        r.setStartDate(i.getStartDate());
        r.setEndDate(i.getEndDate());
        r.setReason(i.getReason());
        r.setStatus(i.getStatus());
        r.setReviewerNotes(i.getReviewerNotes());
        r.setReviewedAt(i.getReviewedAt());
        r.setCreatedAt(i.getCreatedAt());
        return r;
    }
}
