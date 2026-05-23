package com.dym.asistente.controller;

import com.dym.asistente.dto.AttendanceResponse;
import com.dym.asistente.dto.CheckInRequest;
import com.dym.asistente.service.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService attendanceService;

    @PostMapping("/check-in")
    public ResponseEntity<AttendanceResponse> checkIn(
            @RequestBody(required = false) CheckInRequest req) {
        return ResponseEntity.ok(attendanceService.checkIn(req != null ? req : new CheckInRequest()));
    }

    @PostMapping("/check-out")
    public ResponseEntity<AttendanceResponse> checkOut() {
        return ResponseEntity.ok(attendanceService.checkOut());
    }

    @GetMapping("/today")
    public ResponseEntity<AttendanceResponse> getToday() {
        return ResponseEntity.ok(attendanceService.getToday());
    }

    @GetMapping("/today/all")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<AttendanceResponse>> getTodayAll() {
        return ResponseEntity.ok(attendanceService.getTodayAll());
    }

    @GetMapping("/me")
    public ResponseEntity<List<AttendanceResponse>> getMyHistory() {
        return ResponseEntity.ok(attendanceService.getMyHistory());
    }

    @GetMapping("/employee/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<AttendanceResponse>> getEmployeeHistory(@PathVariable Long id) {
        return ResponseEntity.ok(attendanceService.getEmployeeHistory(id));
    }

    @GetMapping("/feed")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<AttendanceResponse>> getFeed() {
        return ResponseEntity.ok(attendanceService.getFeed());
    }
}
