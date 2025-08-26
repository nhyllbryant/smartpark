package com.smartpark.service;

import com.smartpark.domain.*;
import com.smartpark.dto.parkingDTO.CheckInOutResponse;
import com.smartpark.dto.parkingDTO.RegisterLotRequest;
import com.smartpark.dto.parkingDTO.RegisterVehicleRequest;
import com.smartpark.dto.statusDTO.LotStatusResponse;
import com.smartpark.dto.statusDTO.VehiclesInLotResponse;
import com.smartpark.repo.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ParkingService {

    private final ParkingLotRepository lotRepo;
    private final VehicleRepository vehicleRepo;
    private final ParkingSessionRepository sessionRepo;

    @Transactional
    public ParkingLot registerLot(RegisterLotRequest req) {
        ParkingLot lot = ParkingLot.builder()
                .lotId(req.getLotId())
                .location(req.getLocation())
                .capacity(req.getCapacity())
                .occupied(0)
                .costPerMinute(req.getCostPerMinute())
                .build();
        return lotRepo.save(lot);
    }

    @Transactional
    public Vehicle registerVehicle(RegisterVehicleRequest req) {
        VehicleType vt = VehicleType.valueOf(req.getType().toUpperCase());
        Vehicle v = Vehicle.builder()
                .licensePlate(req.getLicensePlate())
                .type(vt)
                .ownerName(req.getOwnerName())
                .build();
        return vehicleRepo.save(v);
    }

    @Transactional
    public CheckInOutResponse checkIn(String lotId, String licensePlate) {
        ParkingLot lot = lotRepo.findById(lotId).orElseThrow(() -> new IllegalArgumentException("Lot not found"));
        Vehicle vehicle = vehicleRepo.findById(licensePlate).orElseThrow(() -> new IllegalArgumentException("Vehicle not found"));

        if (lot.getOccupied() >= lot.getCapacity()) {
            throw new IllegalStateException("Parking lot is full");
        }
        if (sessionRepo.findByVehicleLicensePlateAndCheckOutTimeIsNull(licensePlate).isPresent()) {
            throw new IllegalStateException("Vehicle is already parked in a lot");
        }
        ParkingSession session = ParkingSession.builder()
                .lot(lot).vehicle(vehicle)
                .checkInTime(LocalDateTime.now())
                .build();
        sessionRepo.save(session);

        lot.setOccupied(lot.getOccupied() + 1);
        lotRepo.save(lot);

        return new CheckInOutResponse(lotId, licensePlate, "CHECKED_IN", null, 0);
    }

    @Transactional
    public CheckInOutResponse checkOut(String lotId, String licensePlate) {
        ParkingSession session = sessionRepo.findByVehicleLicensePlateAndCheckOutTimeIsNull(licensePlate)
                .orElseThrow(() -> new IllegalStateException("Vehicle is not currently parked"));
        if (!session.getLot().getLotId().equals(lotId)) {
            throw new IllegalStateException("Vehicle is parked in a different lot");
        }
        LocalDateTime now = LocalDateTime.now();
        long minutes = Math.max(1, Duration.between(session.getCheckInTime(), now).toMinutes()); // round up 1 minute minimum
        int rate = session.getLot().getCostPerMinute();
        int cost = (int) (minutes * rate);

        session.setCheckOutTime(now);
        session.setCostAtCheckout(cost);
        sessionRepo.save(session);

        ParkingLot lot = session.getLot();
        lot.setOccupied(Math.max(0, lot.getOccupied() - 1));
        lotRepo.save(lot);

        return new CheckInOutResponse(lot.getLotId(), licensePlate, "CHECKED_OUT", cost, minutes);
    }

    @Transactional(readOnly = true)
    public LotStatusResponse getStatus(String lotId) {
        ParkingLot lot = lotRepo.findById(lotId).orElseThrow(() -> new IllegalArgumentException("Lot not found"));
        return new LotStatusResponse(lot.getLotId(), lot.getCapacity(), lot.getOccupied(), lot.getAvailable());
    }

    @Transactional(readOnly = true)
    public VehiclesInLotResponse getVehiclesInLot(String lotId) {
        List<String> plates = sessionRepo.findByLotLotIdAndCheckOutTimeIsNull(lotId)
                .stream().map(s -> s.getVehicle().getLicensePlate()).collect(Collectors.toList());
        return new VehiclesInLotResponse(lotId, plates);
    }

    @Transactional
    public int autoEvictOverstayed(long maxMinutes) {
        LocalDateTime cutoff = LocalDateTime.now().minusMinutes(maxMinutes);
        List<ParkingSession> sessions = sessionRepo.findByCheckOutTimeIsNullAndCheckInTimeBefore(cutoff);
        int count = 0;
        for (ParkingSession s : sessions) {
            try {
                checkOut(s.getLot().getLotId(), s.getVehicle().getLicensePlate());
                count++;
            } catch (Exception ignored) {}
        }
        return count;
    }
}
