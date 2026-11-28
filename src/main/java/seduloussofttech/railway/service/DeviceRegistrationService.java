package seduloussofttech.railway.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import seduloussofttech.railway.dto.DeviceRegistrationRequest;
import seduloussofttech.railway.entity.Device;
import seduloussofttech.railway.repository.DeviceRepository;

@Service
@RequiredArgsConstructor
public class DeviceRegistrationService {
    private final DeviceRepository deviceRepository;

    public Device registerDevice(
            DeviceRegistrationRequest request) {

        if (deviceRepository
                .findByDeviceId(
                        request.getDeviceId())
                .isPresent()) {

            throw new RuntimeException(
                    "Device already exists");
        }

        Device device =
                Device.builder()
                        .deviceId(
                                request.getDeviceId())
                        .stationCode(
                                request.getStationCode())
                        .stationName(
                                request.getStationName())
                        .platformName(
                                request.getPlatformName())
                        .toiletName(
                                request.getToiletName())
                        .seatName(
                                request.getSeatName())
                        .active(true)
                        .online(false)
                        .build();

        return deviceRepository.save(
                device);
    }
}
