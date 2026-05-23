package com.dym.asistente.service;

import com.dym.asistente.dto.EmployeeRequest;
import com.dym.asistente.dto.EmployeeResponse;
import com.dym.asistente.entity.Employee;
import com.dym.asistente.exception.ResourceNotFoundException;
import com.dym.asistente.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    public List<EmployeeResponse> getAll() {
        return employeeRepository.findAll().stream().map(this::toResponse).toList();
    }

    public EmployeeResponse getById(Long id) {
        return toResponse(find(id));
    }

    public EmployeeResponse create(EmployeeRequest req) {
        if (employeeRepository.existsByEmail(req.getEmail()))
            throw new IllegalArgumentException("El email ya está registrado");
        if (req.getPassword() == null || req.getPassword().isBlank())
            throw new IllegalArgumentException("La contraseña es requerida");

        long count = employeeRepository.count();
        String code = "EMP" + String.format("%03d", count + 1);

        Employee emp = Employee.builder()
                .employeeCode(code)
                .firstName(req.getFirstName())
                .lastName(req.getLastName())
                .email(req.getEmail())
                .passwordHash(passwordEncoder.encode(req.getPassword()))
                .phone(req.getPhone())
                .department(req.getDepartment())
                .shift(req.getShift())
                .color(req.getColor())
                .hireDate(req.getHireDate())
                .role(req.getRole() != null ? req.getRole() : "EMPLOYEE")
                .build();

        return toResponse(employeeRepository.save(emp));
    }

    public EmployeeResponse update(Long id, EmployeeRequest req) {
        Employee emp = find(id);
        emp.setFirstName(req.getFirstName());
        emp.setLastName(req.getLastName());
        emp.setPhone(req.getPhone());
        emp.setDepartment(req.getDepartment());
        emp.setShift(req.getShift());
        emp.setColor(req.getColor());
        emp.setHireDate(req.getHireDate());
        if (req.getRole() != null) emp.setRole(req.getRole());
        if (req.getPassword() != null && !req.getPassword().isBlank())
            emp.setPasswordHash(passwordEncoder.encode(req.getPassword()));
        return toResponse(employeeRepository.save(emp));
    }

    public void toggle(Long id) {
        Employee emp = find(id);
        emp.setActive(!emp.isActive());
        employeeRepository.save(emp);
    }

    public Employee findEntity(Long id) { return find(id); }

    public Employee findByEmail(String email) {
        return employeeRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado"));
    }

    private Employee find(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado: " + id));
    }

    public EmployeeResponse toResponse(Employee e) {
        EmployeeResponse r = new EmployeeResponse();
        r.setId(e.getId());
        r.setEmployeeCode(e.getEmployeeCode());
        r.setFirstName(e.getFirstName());
        r.setLastName(e.getLastName());
        r.setEmail(e.getEmail());
        r.setPhone(e.getPhone());
        r.setDepartment(e.getDepartment());
        r.setShift(e.getShift());
        r.setColor(e.getColor());
        r.setHireDate(e.getHireDate());
        r.setActive(e.isActive());
        r.setRole(e.getRole());
        r.setFullName(e.getFirstName() + " " + e.getLastName());
        r.setInitials(
                String.valueOf(e.getFirstName().charAt(0)).toUpperCase() +
                        String.valueOf(e.getLastName().charAt(0)).toUpperCase()
        );
        return r;
    }
}
