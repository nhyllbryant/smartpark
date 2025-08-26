package com.smartpark.domain;

import lombok.*;
import javax.persistence.*;
import java.time.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ParkingSession {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private ParkingLot lot;

    @ManyToOne(optional = false)
    private Vehicle vehicle;

    private LocalDateTime checkInTime;

    private LocalDateTime checkOutTime;

    private Integer costAtCheckout; // nullable until checkout

    public boolean isActive() {
        return checkOutTime == null;
    }
}
