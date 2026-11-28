package seduloussofttech.railway.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import seduloussofttech.railway.entity.CleaningEvent;

import java.util.List;
import java.util.Optional;

public interface CleaningEventRepository extends JpaRepository<CleaningEvent,Long> {
    List<CleaningEvent>
    findByStatus(String status);

    Optional<CleaningEvent>
    findByDeviceIdAndStatus(
            String deviceId,
            String status
    );
}
