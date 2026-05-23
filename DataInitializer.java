package com.dym.asistente;

import com.dym.asistente.entity.Employee;
import com.dym.asistente.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (employeeRepository.count() > 0) return;

        employeeRepository.save(Employee.builder()
                .employeeCode("ADM001")
                .firstName("Admin").lastName("DYM")
                .email("admin@dym.com")
                .passwordHash(passwordEncoder.encode("admin123"))
                .department("Administración")
                .shift("Mañana (06:00–14:00)")
                .color("#6366f1")
                .role("ADMIN")
                .build());

        employeeRepository.save(Employee.builder()
                .employeeCode("EMP001")
                .firstName("Ana").lastName("García")
                .email("ana.g@dym.com")
                .passwordHash(passwordEncoder.encode("emp123"))
                .department("Ensamble A")
                .shift("Mañana (06:00–14:00)")
                .color("#10b981")
                .role("EMPLOYEE")
                .build());

        log.info(">>> Datos iniciales insertados: admin@dym.com / admin123 | ana.g@dym.com / emp123");
    }
}
