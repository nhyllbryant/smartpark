package com.smartpark.dto.parkingDTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class CheckInOutResponse {
    private String lotId;
    private String licensePlate;
    private String status; // CHECKED_IN or CHECKED_OUT
    private Integer cost;
    private long minutesParked;
}
