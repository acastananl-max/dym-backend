package com.dym.asistente.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data @AllArgsConstructor
public class LoginResponse {
    private String token;
    private String role;
    private Long employeeId;
    private String fullName;
    private String employeeCode;
    private String department;
}
