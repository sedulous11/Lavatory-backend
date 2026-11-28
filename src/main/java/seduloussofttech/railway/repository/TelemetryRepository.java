package seduloussofttech.railway.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import seduloussofttech.railway.entity.TelemetryHistory;

public interface TelemetryRepository extends JpaRepository<TelemetryHistory,Long> {
}
