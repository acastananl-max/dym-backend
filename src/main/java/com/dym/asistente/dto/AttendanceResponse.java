package com.dym.asistente.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AttendanceResponse {
    private Long id;
    private Long employeeId;
    private String employeeName;
    private String employeeCode;
    private String department;
    private LocalDateTime checkIn;
    private LocalDateTime checkOut;
    private String checkInType;
    private Integer workedMinutes;
    private Integer delayMinutes;
    private Integer extraMinutes;
    private String status;
}
