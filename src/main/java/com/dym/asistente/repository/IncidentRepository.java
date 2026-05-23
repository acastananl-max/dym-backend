package com.dym.asistente.repository;

import com.dym.asistente.entity.Employee;
import com.dym.asistente.entity.Incident;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface IncidentRepository extends JpaRepository<Incident, Long> {
    List<Incident> findByStatus(String status);
    List<Incident> findByEmployee(Employee employee);
    long countByStatus(String status);
}
