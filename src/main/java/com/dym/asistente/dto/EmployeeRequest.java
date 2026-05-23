package com.dym.asistente.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDate;

@Data
public class EmployeeRequest {
    @NotBlank private String firstName;
    @NotBlank private String lastName;
    @NotBlank @Email private String email;
    private String password;
    private String phone;
    @NotBlank private String department;
    @NotBlank private String shift;
    private String color;
    private LocalDate hireDate;
    private String role;
}
