package com.example.backend.Modal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "room")
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String roomNo;
    private String block;
    private Integer capacity;
    private String roomtime;

    public Room() {
    }

    public Room(String roomNo, String block, Integer capacity, String roomtime) {
        this.roomNo = roomNo;
        this.block = block;
        this.capacity = capacity;
        this.roomtime = roomtime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRoomNo() {
        return roomNo;
    }

    public void setRoomNo(String roomNo) {
        this.roomNo = roomNo;
    }

    public String getBlock() {
        return block;
    }

    public void setBlock(String block) {
        this.block = block;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public String getRoomtime() {
        return roomtime;
    }

    public void setRoomtime(String roomtime) {
        this.roomtime = roomtime;
    }

    @Override
    public String toString() {
        return "room [id=" + id + ", roomNo=" + roomNo + ", block=" + block + ", capacity=" + capacity + ", roomtime=" + roomtime + "]";
    }
}
