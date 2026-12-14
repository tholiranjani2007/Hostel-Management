package com.example.backend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.backend.Modal.Room;

public interface RoomRepository extends JpaRepository<Room, Long> {
}
