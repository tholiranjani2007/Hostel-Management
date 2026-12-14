package com.example.backend.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.backend.Repository.RoomRepository;
import com.example.backend.Modal.Room;

@Service
public class RoomService {

    private final RoomRepository roomRepo;

    public RoomService(RoomRepository roomRepo) {
        this.roomRepo = roomRepo;
    }

    public List<Room> getAllRooms() {
        return roomRepo.findAll();
    }

    public Optional<Room> getRoomById(Long id) {
        return roomRepo.findById(id);
    }

    public Room addRoom(Room roomData) {
        return roomRepo.save(roomData); 
    }

    public Optional<Room> updateRoom(Long id, Room newData) {
        return roomRepo.findById(id).map(existing -> {
            existing.setRoomNo(newData.getRoomNo());
            existing.setBlock(newData.getBlock());
            existing.setCapacity(newData.getCapacity());
            existing.setRoomtime(newData.getRoomtime());
            return roomRepo.save(existing);
        });
    }

    public boolean deleteRoom(Long id) {
        if (!roomRepo.existsById(id)) {
            return false;
        }
        roomRepo.deleteById(id);
        return true;
    }
}
