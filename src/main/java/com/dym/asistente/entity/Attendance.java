package com.dym.asistente.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "attendance")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "employee_id")
    private Employee employee;

    @Column(nullable = false)
    private LocalDateTime checkIn;

    private LocalDateTime checkOut;

    @Column(nullable = false)
    @Builder.Default
    private String checkInType = "WEB";

    private Integer workedMinutes;

    @Builder.Default
    private Integer delayMinutes = 0;

    @Builder.Default
    private Integer extraMinutes = 0;

    @Column(nullable = false)
    @Builder.Default
    private String status = "PRESENT";
}
