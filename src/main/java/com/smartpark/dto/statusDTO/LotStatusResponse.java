package com.smartpark.dto.statusDTO;

import lombok.*;

@Getter @Setter @AllArgsConstructor
public class LotStatusResponse {
    private String lotId;
    private int capacity;
    private int occupied;
    private int available;
}

