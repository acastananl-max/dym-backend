package com.dym.asistente.dto;

import lombok.Data;
import java.util.List;

@Data
public class DashboardSummary {
    private long totalEmployees;
    private long presentToday;
    private long absentToday;
    private long lateToday;
    private long pendingIncidents;
    private long extraMinutesToday;
    private List<AttendanceResponse> recentFeed;
}
