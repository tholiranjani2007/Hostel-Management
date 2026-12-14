package com.example.backend.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.backend.Modal.RoomUser;

public interface UserRepository extends JpaRepository<RoomUser, Long> {

    Optional<RoomUser> findByUsername(String username);

    boolean existsByUsername(String username);
}
