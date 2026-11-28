package seduloussofttech.railway.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "device_current_status")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeviceCurrentStatus {

    @Id
    private String deviceId;

    private Integer gasValue;

    private Integer peopleCount;

    private Boolean occupied;

    private Boolean maintenanceMode;

    private Boolean gasCleaningAlert;

    private Boolean usageCleaningAlert;

    private Boolean usageDetected;

    private LocalDateTime updatedAt;
}