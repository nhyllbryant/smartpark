package com.smartpark.dto.parkingDTO;

import lombok.*;
import javax.validation.constraints.*;

@Getter @Setter
public class RegisterLotRequest {
    @NotBlank @Size(max = 50)
    private String lotId;
    @NotBlank
    private String location;
    @Min(0)
    private int capacity;
    @Min(0)
    private int costPerMinute;
}

