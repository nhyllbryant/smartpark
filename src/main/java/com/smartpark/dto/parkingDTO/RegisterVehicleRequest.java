package com.smartpark.dto.parkingDTO;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

@Getter
@Setter
public class RegisterVehicleRequest {
    @Pattern(regexp = "^[A-Za-z0-9-]+$")
    private String licensePlate;
    @NotBlank
    private String type;
    @Pattern(regexp = "^[A-Za-z ]+$")
    private String ownerName;
}
