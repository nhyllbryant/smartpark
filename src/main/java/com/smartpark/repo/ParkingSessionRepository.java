package com.smartpark.repo;

import com.smartpark.domain.ParkingSession;
import com.smartpark.domain.Vehicle;
import com.smartpark.domain.ParkingLot;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
import java.time.*;

public interface ParkingSessionRepository extends JpaRepository<ParkingSession, Long> {
    Optional<ParkingSession> findByVehicleLicensePlateAndCheckOutTimeIsNull(String licensePlate);
    List<ParkingSession> findByLotLotIdAndCheckOutTimeIsNull(String lotId);
    List<ParkingSession> findByCheckOutTimeIsNullAndCheckInTimeBefore(LocalDateTime cutoff);
}
