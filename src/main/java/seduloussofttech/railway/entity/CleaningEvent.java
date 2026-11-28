package seduloussofttech.railway.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "cleaning_events")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CleaningEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String deviceId;

    private String reason;

    private String status;

    private LocalDateTime openedAt;

    private LocalDateTime closedAt;
}
