package com.smartpark.jobs;

import com.smartpark.service.ParkingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class OverstayEvictJob {

    private final ParkingService parkingService;

    // every minute
    @Scheduled(fixedDelay = 60000)
    public void evict() {
        int removed = parkingService.autoEvictOverstayed(15);
        if (removed > 0) {
            log.info("Auto-evicted {} vehicle(s) that stayed over 15 minutes.", removed);
        }
    }
}
