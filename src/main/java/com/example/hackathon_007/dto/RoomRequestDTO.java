package com.example.hackathon_007.dto;

import com.example.hackathon_007.entity.RoomStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoomRequestDTO {
    @NotBlank(message = "So phong khong duoc de trong")
    private String roomNumber;

    @NotBlank(message = "Loai phong khong duoc de trong")
    private String roomType;

    @NotNull(message = "Gia phong khong duoc de trong")
    @Positive(message = "Gia phong phai lon hon 0")
    private Double pricePerNight;

    @NotNull(message = "Trang thai phong khong duoc de trong")
    private RoomStatus status;
}
