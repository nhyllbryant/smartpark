package com.smartpark.domain;

import javax.persistence.*;
import javax.validation.constraints.*;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ParkingLot {
    @Id
    @Size(max = 50)
    private String lotId;

    @NotBlank
    private String location;

    @Min(0)
    private int capacity;

    @Min(0)
    private int occupied;

    @Min(0)
    private int costPerMinute; // in currency units per minute

    public int getAvailable() {
        return Math.max(0, capacity - occupied);
    }
}
