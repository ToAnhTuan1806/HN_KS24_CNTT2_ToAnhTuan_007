package com.example.hackathon_007.service;

import com.example.hackathon_007.dto.RoomReponeDTO;
import com.example.hackathon_007.dto.RoomRequestDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface RoomService {
    RoomReponeDTO create(RoomRequestDTO requestDTO);

    Page<RoomReponeDTO> getAll(String keyword, Pageable pageable);

    RoomReponeDTO updatePut(Long id, RoomRequestDTO requestDTO);

    RoomReponeDTO updatePatch(Long id, RoomRequestDTO requestDTO);

    void delete(Long id);
}
