package seduloussofttech.railway.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import seduloussofttech.railway.dto.DeviceRegistrationRequest;
import seduloussofttech.railway.dto.TelemetryRequest;
import seduloussofttech.railway.entity.CleaningEvent;
import seduloussofttech.railway.entity.Device;
import seduloussofttech.railway.entity.DeviceCurrentStatus;
import seduloussofttech.railway.repository.CleaningEventRepository;
import seduloussofttech.railway.repository.DeviceCurrentStatusRepository;
import seduloussofttech.railway.service.CleaningService;
import seduloussofttech.railway.service.DeviceRegistrationService;
import seduloussofttech.railway.service.TelemetryService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/devices")
@RequiredArgsConstructor
public class DeviceController {

    private final TelemetryService telemetryService;

    private final DeviceRegistrationService deviceRegistrationService;

    private final DeviceCurrentStatusRepository deviceCurrentStatusRepository;

    private final CleaningService cleaningService;

    private final CleaningEventRepository cleaningEventRepository;

     @GetMapping("/check")
    public String check(){
        return "Working successfully...";
    }

    @PostMapping("/{deviceId}/telemetry")
    public ResponseEntity<?> telemetry(
            @PathVariable String deviceId,
            @RequestBody TelemetryRequest request) {

        telemetryService.saveTelemetry(request);

        return ResponseEntity.ok(
                Map.of(
                        "success", true,
                        "message",
                        "Telemetry Saved"
                )
        );
    }


    @PostMapping("/register")
    public ResponseEntity<?> registerDevice(
            @RequestBody
            DeviceRegistrationRequest request) {

        Device device =
                deviceRegistrationService
                        .registerDevice(request);

        return ResponseEntity.ok(
                Map.of(
                        "message",
                        "Device Registered",
                        "deviceId",
                        device.getDeviceId()
                )
        );
    }

    // Device current status:
    @GetMapping("/{deviceId}/status")
    public ResponseEntity<?> getStatus(
            @PathVariable String deviceId) {

        DeviceCurrentStatus status =
                deviceCurrentStatusRepository
                        .findById(deviceId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Status not found"));

        return ResponseEntity.ok(status);
    }


    @PostMapping(
            "/{deviceId}/cleaning-complete")
    public ResponseEntity<?> completeCleaning(
            @PathVariable String deviceId) {

        cleaningService.completeCleaning(
                deviceId);

        return ResponseEntity.ok(
                Map.of(
                        "success",true
                )
        );
    }



    @GetMapping("/alerts")
    public List<CleaningEvent> alerts() {

        return cleaningEventRepository
                .findByStatus("OPEN");
    }

}
