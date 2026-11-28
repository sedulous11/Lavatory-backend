package seduloussofttech.railway.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import seduloussofttech.railway.entity.CleaningEvent;
import seduloussofttech.railway.repository.CleaningEventRepository;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CleaningService {

    private final CleaningEventRepository repository;

    public void createEvent(
            String deviceId,
            String reason) {

        boolean alreadyOpen =
                repository
                        .findByDeviceIdAndStatus(
                                deviceId,
                                "OPEN")
                        .isPresent();

        if (alreadyOpen)
            return;

        CleaningEvent event =
                CleaningEvent.builder()
                        .deviceId(deviceId)
                        .reason(reason)
                        .status("OPEN")
                        .openedAt(
                                LocalDateTime.now())
                        .build();

        repository.save(event);
    }

    // complete cleaning

    public void completeCleaning(
            String deviceId) {

        CleaningEvent event =
                repository
                        .findByDeviceIdAndStatus(
                                deviceId,
                                "OPEN")
                        .orElseThrow();

        event.setStatus("CLOSED");

        event.setClosedAt(
                LocalDateTime.now());

        repository.save(event);
    }

}