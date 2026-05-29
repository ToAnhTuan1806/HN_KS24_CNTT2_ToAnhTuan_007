package com.example.hackathon_007.service.impl;

import com.example.hackathon_007.dto.RoomReponeDTO;
import com.example.hackathon_007.dto.RoomRequestDTO;
import com.example.hackathon_007.entity.Room;
import com.example.hackathon_007.exception.ResourceNotFoundException;
import com.example.hackathon_007.repository.RoomRepository;
import com.example.hackathon_007.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {
    private final RoomRepository roomRepository;

    @Override
    public RoomReponeDTO create(RoomRequestDTO requestDTO) {
        Room room= Room.builder().
            roomNumber(requestDTO.getRoomNumber())
                .roomType(requestDTO.getRoomType())
                .pricePerNight(requestDTO.getPricePerNight())
                .status(requestDTO.getStatus())
                .isDeleted(false)
                .build();

        Room saved = roomRepository.save(room);
        return mapToResponse(saved);
    }

    @Override
    public Page<RoomReponeDTO> getAll(String keyword, Pageable pageable) {
        return roomRepository.findByKeyword(keyword, pageable).map(this::mapToResponse);
    }

    @Override
    public RoomReponeDTO updatePut(Long id, RoomRequestDTO requestDTO) {
        Room room = roomRepository.findActiveById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Khong tim thay phong voi ID: " + id));

        room.setRoomNumber(requestDTO.getRoomNumber());
        room.setRoomType(requestDTO.getRoomType());
        room.setPricePerNight(requestDTO.getPricePerNight());
        room.setStatus(requestDTO.getStatus());

        return mapToResponse(roomRepository.save(room));
    }

    @Override
    public RoomReponeDTO updatePatch(Long id, RoomRequestDTO requestDTO) {
        Room room = roomRepository.findActiveById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Khong tim thay phong voi ID: " + id));

        if (requestDTO.getRoomNumber() != null && !requestDTO.getRoomNumber().isBlank()) {
            room.setRoomNumber(requestDTO.getRoomNumber());
        }
        if (requestDTO.getRoomType() != null && !requestDTO.getRoomType().isBlank()) {
            room.setRoomType(requestDTO.getRoomType());
        }
        if (requestDTO.getPricePerNight() != null) {
            if (requestDTO.getPricePerNight() <= 0) throw new IllegalArgumentException("Gia phong phai lon hon 0");
            room.setPricePerNight(requestDTO.getPricePerNight());
        }
        if (requestDTO.getStatus() != null) {
            room.setStatus(requestDTO.getStatus());
        }
        return mapToResponse(roomRepository.save(room));
    }

    @Override
    public void delete(Long id) {
        Room room = roomRepository.findActiveById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Khong tim thay phong ID: " + id));

        room.setDeleted(true);
        roomRepository.save(room);
    }

    private RoomReponeDTO mapToResponse(Room room) {
        RoomReponeDTO response = new RoomReponeDTO();
        response.setId(room.getId());
        response.setRoomNumber(room.getRoomNumber());
        response.setRoomType(room.getRoomType());
        response.setPricePerNight(room.getPricePerNight());
        response.setStatus(room.getStatus());
        return response;
    }
}
