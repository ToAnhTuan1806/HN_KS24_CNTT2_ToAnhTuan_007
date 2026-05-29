package com.example.hackathon_007.repository;

import com.example.hackathon_007.entity.Room;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface RoomRepository extends JpaRepository<Room, Long> {
    @Query("SELECT r FROM Room r WHERE r.isDeleted = false AND " +
            "(:keyword IS NULL OR LOWER(r.roomNumber) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(r.roomType) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<Room> findByKeyword(@Param("keyword") String keyword, Pageable pageable);

    @Query("SELECT r FROM Room r WHERE r.id = :id AND r.isDeleted = false")
    java.util.Optional<Room> findActiveById(@Param("id") Long id);
}
