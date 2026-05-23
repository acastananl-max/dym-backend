package com.dym.asistente.service;

import com.dym.asistente.dto.AttendanceResponse;
import com.dym.asistente.dto.CheckInRequest;
import com.dym.asistente.entity.Attendance;
import com.dym.asistente.entity.Employee;
import com.dym.asistente.repository.AttendanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.*;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final EmployeeService employeeService;

    public AttendanceResponse checkIn(CheckInRequest req) {
        Employee emp = currentEmployee();
        LocalDateTime dayStart = LocalDate.now().atStartOfDay();
        LocalDateTime dayEnd   = dayStart.plusDays(1);

        if (attendanceRepository.findByEmployeeAndCheckInBetween(emp, dayStart, dayEnd).isPresent())
            throw new IllegalStateException("Ya tienes un check-in registrado hoy");

        LocalDateTime now        = LocalDateTime.now();
        LocalTime     shiftStart = shiftStartTime(emp.getShift());
        int delay = (int) Math.max(0,
                Duration.between(now.toLocalDate().atTime(shiftStart), now).toMinutes());

        Attendance att = Attendance.builder()
                .employee(emp)
                .checkIn(now)
                .checkInType(req.getType() != null ? req.getType() : "WEB")
                .delayMinutes(delay)
                .status(delay > 0 ? "LATE" : "PRESENT")
                .build();

        return toResponse(attendanceRepository.save(att));
    }

    public AttendanceResponse checkOut() {
        Employee emp = currentEmployee();
        LocalDateTime dayStart = LocalDate.now().atStartOfDay();
        LocalDateTime dayEnd   = dayStart.plusDays(1);

        Attendance att = attendanceRepository.findByEmployeeAndCheckInBetween(emp, dayStart, dayEnd)
                .orElseThrow(() -> new IllegalStateException("No tienes check-in registrado hoy"));
        if (att.getCheckOut() != null)
            throw new IllegalStateException("Ya realizaste el check-out hoy");

        LocalDateTime now    = LocalDateTime.now();
        int worked = (int) Duration.between(att.getCheckIn(), now).toMinutes();
        int extra  = Math.max(0, worked - 480);

        att.setCheckOut(now);
        att.setWorkedMinutes(worked);
        att.setExtraMinutes(extra);
        att.setStatus(worked < 480 ? "PARTIAL" : att.getStatus());

        return toResponse(attendanceRepository.save(att));
    }

    public AttendanceResponse getToday() {
        Employee emp = currentEmployee();
        LocalDateTime s = LocalDate.now().atStartOfDay();
        return attendanceRepository.findByEmployeeAndCheckInBetween(emp, s, s.plusDays(1))
                .map(this::toResponse).orElse(null);
    }

    public List<AttendanceResponse> getTodayAll() {
        LocalDateTime s = LocalDate.now().atStartOfDay();
        return attendanceRepository.findAllByCheckInBetween(s, s.plusDays(1))
                .stream().map(this::toResponse).toList();
    }

    public List<AttendanceResponse> getMyHistory() {
        return attendanceRepository.findByEmployee(currentEmployee())
                .stream().map(this::toResponse).toList();
    }

    public List<AttendanceResponse> getEmployeeHistory(Long employeeId) {
        return attendanceRepository.findByEmployee(employeeService.findEntity(employeeId))
                .stream().map(this::toResponse).toList();
    }

    public List<AttendanceResponse> getFeed() {
        return attendanceRepository.findRecentFeed(PageRequest.of(0, 20))
                .stream().map(this::toResponse).toList();
    }

    private Employee currentEmployee() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return employeeService.findByEmail(email);
    }

    private LocalTime shiftStartTime(String shift) {
        if (shift.startsWith("Tarde"))  return LocalTime.of(14, 0);
        if (shift.startsWith("Noche")) return LocalTime.of(22, 0);
        return LocalTime.of(6, 0);
    }

    public AttendanceResponse toResponse(Attendance a) {
        AttendanceResponse r = new AttendanceResponse();
        r.setId(a.getId());
        r.setEmployeeId(a.getEmployee().getId());
        r.setEmployeeName(a.getEmployee().getFirstName() + " " + a.getEmployee().getLastName());
        r.setEmployeeCode(a.getEmployee().getEmployeeCode());
        r.setDepartment(a.getEmployee().getDepartment());
        r.setCheckIn(a.getCheckIn());
        r.setCheckOut(a.getCheckOut());
        r.setCheckInType(a.getCheckInType());
        r.setWorkedMinutes(a.getWorkedMinutes());
        r.setDelayMinutes(a.getDelayMinutes());
        r.setExtraMinutes(a.getExtraMinutes());
        r.setStatus(a.getStatus());
        return r;
    }
}

