package com.dym.asistente.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;

@Data
public class IncidentRequest {
    @NotBlank private String type;
    @NotNull  private LocalDate startDate;
    private LocalDate endDate;
    @NotBlank private String reason;
}
