package com.example.hackathon_007.controller;

import com.example.hackathon_007.dto.RoomReponeDTO;
import com.example.hackathon_007.dto.RoomRequestDTO;
import com.example.hackathon_007.service.RoomService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/rooms")
@RequiredArgsConstructor
public class RoomController {
    private final RoomService roomService;

    @PostMapping
    public ResponseEntity<RoomReponeDTO> create(@Valid @RequestBody RoomRequestDTO requestDTO) {
        return new ResponseEntity<>(roomService.create(requestDTO), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<RoomReponeDTO>> getAll(
            @RequestParam(value = "keyword", required = false) String keyword,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(roomService.getAll(keyword, pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RoomReponeDTO> updatePut(
            @PathVariable Long id,
            @Valid @RequestBody RoomRequestDTO requestDTO) {
        return ResponseEntity.ok(roomService.updatePut(id, requestDTO));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<RoomReponeDTO> updatePatch(
            @PathVariable Long id,
            @RequestBody RoomRequestDTO requestDTO) {
        return ResponseEntity.ok(roomService.updatePatch(id, requestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        roomService.delete(id);
        return ResponseEntity.ok("Xoa thong tin phong thanh cong.");
    }
}
