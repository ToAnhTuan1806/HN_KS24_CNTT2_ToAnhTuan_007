package com.example.hackathon_007.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table (name = "rooms")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false)
    private String roomNumber;
    @Column (nullable = false)
    private String roomType;
    @Column (nullable = false)
    private Double pricePerNight;
    @Column (nullable = false)
    @Enumerated(EnumType.STRING)
    private RoomStatus status;
    @Column (name = "is_deleted", nullable = false)
    private  boolean isDeleted=false;
}
