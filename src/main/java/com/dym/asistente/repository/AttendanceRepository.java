package com.dym.asistente.repository;

import com.dym.asistente.entity.Attendance;
import com.dym.asistente.entity.Employee;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    Optional<Attendance> findByEmployeeAndCheckInBetween(
            Employee employee, LocalDateTime start, LocalDateTime end);

    List<Attendance> findByEmployee(Employee employee);

    @Query("SELECT a FROM Attendance a WHERE a.checkIn BETWEEN :start AND :end ORDER BY a.checkIn DESC")
    List<Attendance> findAllByCheckInBetween(LocalDateTime start, LocalDateTime end);

    @Query("SELECT a FROM Attendance a ORDER BY a.checkIn DESC")
    List<Attendance> findRecentFeed(Pageable pageable);

    long countByCheckInBetween(LocalDateTime start, LocalDateTime end);

    @Query("SELECT COUNT(a) FROM Attendance a WHERE a.checkIn BETWEEN :start AND :end AND a.delayMinutes > 0")
    long countLateByCheckInBetween(LocalDateTime start, LocalDateTime end);

    @Query("SELECT COALESCE(SUM(a.extraMinutes), 0) FROM Attendance a WHERE a.checkIn BETWEEN :start AND :end")
    long sumExtraMinutesByCheckInBetween(LocalDateTime start, LocalDateTime end);
}
