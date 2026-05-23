package com.dym.asistente.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class IncidentResponse {
    private Long id;
    private Long employeeId;
    private String employeeName;
    private String employeeCode;
    private String department;
    private String type;
    private LocalDate startDate;
    private LocalDate endDate;
    private String reason;
    private String status;
    private String reviewerNotes;
    private LocalDateTime reviewedAt;
    private LocalDateTime createdAt;
}
