package com.dym.asistente.controller;

import com.dym.asistente.dto.IncidentRequest;
import com.dym.asistente.dto.IncidentResponse;
import com.dym.asistente.dto.ReviewRequest;
import com.dym.asistente.service.IncidentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/incidents")
@RequiredArgsConstructor
public class IncidentController {

    private final IncidentService incidentService;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<IncidentResponse>> getAll() {
        return ResponseEntity.ok(incidentService.getAll());
    }

    @GetMapping("/pending")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<IncidentResponse>> getPending() {
        return ResponseEntity.ok(incidentService.getPending());
    }

    @GetMapping("/me")
    public ResponseEntity<List<IncidentResponse>> getMine() {
        return ResponseEntity.ok(incidentService.getMine());
    }

    @PostMapping
    public ResponseEntity<IncidentResponse> create(@Valid @RequestBody IncidentRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(incidentService.create(req));
    }

    @PutMapping("/{id}/approve")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<IncidentResponse> approve(@PathVariable Long id,
                                                    @RequestBody(required = false) ReviewRequest req) {
        return ResponseEntity.ok(incidentService.approve(id, req));
    }

    @PutMapping("/{id}/reject")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<IncidentResponse> reject(@PathVariable Long id,
                                                   @RequestBody(required = false) ReviewRequest req) {
        return ResponseEntity.ok(incidentService.reject(id, req));
    }
}
