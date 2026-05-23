package com.dym.asistente.service;

import com.dym.asistente.dto.DashboardSummary;
import com.dym.asistente.repository.AttendanceRepository;
import com.dym.asistente.repository.EmployeeRepository;
import com.dym.asistente.repository.IncidentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final EmployeeRepository employeeRepository;
    private final AttendanceRepository attendanceRepository;
    private final IncidentRepository incidentRepository;
    private final AttendanceService attendanceService;

    public DashboardSummary getSummary() {
        LocalDateTime s = LocalDate.now().atStartOfDay();
        LocalDateTime e = s.plusDays(1);

        long total   = employeeRepository.countByActiveTrue();
        long present = attendanceRepository.countByCheckInBetween(s, e);
        long late    = attendanceRepository.countLateByCheckInBetween(s, e);
        long pending = incidentRepository.countByStatus("PENDING");
        long extra   = attendanceRepository.sumExtraMinutesByCheckInBetween(s, e);

        DashboardSummary summary = new DashboardSummary();
        summary.setTotalEmployees(total);
        summary.setPresentToday(present);
        summary.setAbsentToday(Math.max(0, total - present));
        summary.setLateToday(late);
        summary.setPendingIncidents(pending);
        summary.setExtraMinutesToday(extra);
        summary.setRecentFeed(attendanceService.getFeed());
        return summary;
    }
}
