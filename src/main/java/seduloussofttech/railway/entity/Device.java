package seduloussofttech.railway.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "devices")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Device {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String deviceId;

    private String stationCode;

    private String stationName;

    private String platformName;

    private String toiletName;

    private String seatName;

    private Boolean active = true;

    private Boolean online = false;

    private LocalDateTime lastSeen;

    private LocalDateTime lastCleanedAt;
}