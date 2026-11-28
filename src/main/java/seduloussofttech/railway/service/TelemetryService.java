package seduloussofttech.railway.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import seduloussofttech.railway.dto.TelemetryRequest;
import seduloussofttech.railway.entity.Device;
import seduloussofttech.railway.entity.DeviceCurrentStatus;
import seduloussofttech.railway.entity.TelemetryHistory;
import seduloussofttech.railway.repository.DeviceCurrentStatusRepository;
import seduloussofttech.railway.repository.DeviceRepository;
import seduloussofttech.railway.repository.TelemetryRepository;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TelemetryService {

    private final DeviceRepository deviceRepository;

    private final TelemetryRepository telemetryRepository;

    private final DeviceCurrentStatusRepository statusRepository;

    private final CleaningService cleaningService;

    public void saveTelemetry(
            TelemetryRequest request) {

        Device device =
                deviceRepository
                        .findByDeviceId(
                                request.getDeviceId()
                        )
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Device Not Registered"
                                )
                        );

        device.setOnline(true);

        device.setLastSeen(
                LocalDateTime.now()
        );

        deviceRepository.save(device);

        TelemetryHistory telemetry =
                TelemetryHistory.builder()
                        .deviceId(
                                request.getDeviceId()
                        )
                        .gasValue(
                                request.getGasValue()
                        )
                        .peopleCount(
                                request.getPeopleCount()
                        )
                        .occupied(
                                request.getOccupied()
                        )
                        .maintenanceMode(
                                request.getMaintenanceMode()
                        )
                        .gasCleaningAlert(
                                request.getGasCleaningAlert()
                        )
                        .usageCleaningAlert(
                                request.getUsageCleaningAlert()
                        )
                        .usageDetected(
                                request.getUsageDetected()
                        )
                        .createdAt(
                                LocalDateTime.now()
                        )
                        .build();

        telemetryRepository.save(
                telemetry
        );

        DeviceCurrentStatus status =
                statusRepository
                        .findById(
                                request.getDeviceId()
                        )
                        .orElse(
                                new DeviceCurrentStatus()
                        );

        status.setDeviceId(
                request.getDeviceId()
        );

        status.setGasValue(
                request.getGasValue()
        );

        status.setPeopleCount(
                request.getPeopleCount()
        );

        status.setOccupied(
                request.getOccupied()
        );

        status.setMaintenanceMode(
                request.getMaintenanceMode()
        );

        status.setGasCleaningAlert(
                request.getGasCleaningAlert()
        );

        status.setUsageCleaningAlert(
                request.getUsageCleaningAlert()
        );

        status.setUsageDetected(
                request.getUsageDetected()
        );

        status.setUpdatedAt(
                LocalDateTime.now()
        );

        statusRepository.save(
                status
        );

        if (Boolean.TRUE.equals(
                request.getUsageCleaningAlert())) {

            cleaningService.createEvent(
                    request.getDeviceId(),
                    "USAGE_LIMIT");
        }

        if (Boolean.TRUE.equals(
                request.getGasCleaningAlert())) {

            cleaningService.createEvent(
                    request.getDeviceId(),
                    "HIGH_GAS");
        }
    }



}