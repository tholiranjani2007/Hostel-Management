package com.example.backend.Controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.Modal.Room;
import com.example.backend.Services.RoomService;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api")
public class RoomController {

    private final RoomService roomservice;

    public RoomController(RoomService roomservice) {
        this.roomservice = roomservice;
    }

    @GetMapping("/rooms")
    public ResponseEntity<List<Room>> getallrooms() {
        return ResponseEntity.ok(roomservice.getAllRooms());
    }

    @GetMapping("/rooms/{id}")
    public ResponseEntity<Room> getroombyid(@PathVariable Long id) {
        return roomservice.getRoomById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/rooms")
    public ResponseEntity<Room> addroom(@RequestBody Room roomdata) {
        return ResponseEntity.status(HttpStatus.CREATED).body(roomservice.addRoom(roomdata));
    }

    @PutMapping("/rooms/{id}")
    public ResponseEntity<Room> updateroom(@PathVariable Long id, @RequestBody Room roomdata) {
        return roomservice.updateRoom(id, roomdata)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/rooms/{id}")
    public ResponseEntity<String> deleteroom(@PathVariable Long id) {
        if (roomservice.deleteRoom(id)) {
            return ResponseEntity.ok("Room deleted");
        }
        return ResponseEntity.notFound().build();
    }
}
