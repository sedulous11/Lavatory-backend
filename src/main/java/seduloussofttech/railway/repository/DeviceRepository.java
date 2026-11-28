package seduloussofttech.railway.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import seduloussofttech.railway.entity.Device;

import java.util.Optional;

public interface DeviceRepository extends JpaRepository<Device,Long> {

    Optional<Device> findByDeviceId(String deviceId);
}
