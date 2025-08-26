package com.smartpark.dto.statusDTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class VehiclesInLotResponse {
    private String lotId;
    private List<String> licensePlates;
}
