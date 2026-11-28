package seduloussofttech.railway.dto;


import lombok.Data;

@Data
public class DeviceRegistrationRequest {

    private String deviceId;

    private String stationCode;

    private String stationName;

    private String platformName;

    private String toiletName;

    private String seatName;
}