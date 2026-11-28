package seduloussofttech.railway.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "telemetry_history")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TelemetryHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String deviceId;

    private Integer gasValue;

    private Integer peopleCount;

    private Boolean occupied;

    private Boolean maintenanceMode;

    private Boolean gasCleaningAlert;

    private Boolean usageCleaningAlert;

    private Boolean usageDetected;

    private LocalDateTime createdAt;
}