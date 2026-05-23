package com.dym.asistente.service;

import com.dym.asistente.dto.LoginRequest;
import com.dym.asistente.dto.LoginResponse;
import com.dym.asistente.entity.Employee;
import com.dym.asistente.repository.EmployeeRepository;
import com.dym.asistente.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authManager;
    private final EmployeeRepository employeeRepository;
    private final JwtUtil jwtUtil;

    public LoginResponse login(LoginRequest request) {
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );
        Employee emp = employeeRepository.findByEmail(request.getEmail()).orElseThrow();
        String token = jwtUtil.generate(emp.getEmail(), emp.getRole(), emp.getId());
        return new LoginResponse(token, emp.getRole(), emp.getId(),
                emp.getFirstName() + " " + emp.getLastName(),
                emp.getEmployeeCode(), emp.getDepartment());
    }
}
