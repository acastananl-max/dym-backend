package com.dym.asistente.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class EmployeeResponse {
    private Long id;
    private String employeeCode;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String department;
    private String shift;
    private String color;
    private LocalDate hireDate;
    private boolean active;
    private String role;
    private String fullName;
    private String initials;
}
