package com.example.hackathon_007.dto;

import com.example.hackathon_007.entity.RoomStatus;
import lombok.Data;

@Data
public class RoomReponeDTO {
    private Long id;
    private String roomNumber;
    private String roomType;
    private Double pricePerNight;
    private RoomStatus status;
}
