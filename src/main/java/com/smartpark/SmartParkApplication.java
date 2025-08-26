package com.smartpark;

import com.smartpark.domain.ParkingLot;
import com.smartpark.domain.Vehicle;
import com.smartpark.domain.VehicleType;
import com.smartpark.repo.ParkingLotRepository;
import com.smartpark.repo.VehicleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SmartParkApplication {
    public static void main(String[] args) {
        SpringApplication.run(SmartParkApplication.class, args);
    }

    @Bean
    CommandLineRunner init(ParkingLotRepository lotRepo, VehicleRepository vehicleRepo) {
        return args -> {
            lotRepo.save(new ParkingLot("LOT-A","Downtown",5,0,2));
            lotRepo.save(new ParkingLot("LOT-B","Airport",10,0,3));

            vehicleRepo.save(new Vehicle("ABC-123", VehicleType.CAR, "Lebron James"));
            vehicleRepo.save(new Vehicle("XYZ-789", VehicleType.MOTORCYCLE, "Stephen Curry"));
        };
    }
}
