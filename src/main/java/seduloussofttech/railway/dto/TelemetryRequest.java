package seduloussofttech.railway.dto;


import lombok.Data;

@Data
public class TelemetryRequest {

    private String deviceId;

    private Integer gasValue;

    private Integer peopleCount;

    private Boolean occupied;

    private Boolean maintenanceMode;

    private Boolean gasCleaningAlert;

    private Boolean usageCleaningAlert;

    private Boolean usageDetected;
}