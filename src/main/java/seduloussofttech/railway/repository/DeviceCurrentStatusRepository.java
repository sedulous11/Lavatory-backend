package seduloussofttech.railway.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import seduloussofttech.railway.entity.DeviceCurrentStatus;

public interface DeviceCurrentStatusRepository extends JpaRepository<DeviceCurrentStatus,String> {
}
