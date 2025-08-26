package com.smartpark.controller;

import com.smartpark.domain.ParkingLot;
import com.smartpark.dto.parkingDTO.CheckInOutResponse;
import com.smartpark.dto.parkingDTO.RegisterLotRequest;
import com.smartpark.dto.parkingDTO.RegisterVehicleRequest;
import com.smartpark.dto.statusDTO.LotStatusResponse;
import com.smartpark.dto.statusDTO.VehiclesInLotResponse;
import com.smartpark.service.ParkingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api")
@Validated
@RequiredArgsConstructor
public class ParkingController {

    private final ParkingService service;

    @PostMapping("/lots")
    public ResponseEntity<ParkingLot> registerLot(@Valid @RequestBody RegisterLotRequest req) {
        return ResponseEntity.ok(service.registerLot(req));
    }

    @PostMapping("/vehicles")
    public ResponseEntity<?> registerVehicle(@Valid @RequestBody RegisterVehicleRequest req) {
        return ResponseEntity.ok(service.registerVehicle(req));
    }

    @PostMapping("/lots/{lotId}/checkin")
    public ResponseEntity<CheckInOutResponse> checkIn(@PathVariable String lotId, @RequestParam String licensePlate) {
        return ResponseEntity.ok(service.checkIn(lotId, licensePlate));
    }

    @PostMapping("/lots/{lotId}/checkout")
    public ResponseEntity<CheckInOutResponse> checkOut(@PathVariable String lotId, @RequestParam String licensePlate) {
        return ResponseEntity.ok(service.checkOut(lotId, licensePlate));
    }

    @GetMapping("/lots/{lotId}/status")
    public ResponseEntity<LotStatusResponse> status(@PathVariable String lotId) {
        return ResponseEntity.ok(service.getStatus(lotId));
    }

    @GetMapping("/lots/{lotId}/vehicles")
    public ResponseEntity<VehiclesInLotResponse> vehicles(@PathVariable String lotId) {
        return ResponseEntity.ok(service.getVehiclesInLot(lotId));
    }
}
