


package com.example.backend.Modal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "room_user")
public class RoomUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String password;
    private String role;
    private String roomNo;
    private String block;
    private String roomtime;

    public RoomUser() {
    }

    public RoomUser(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public RoomUser(String username, String password, String role, String roomNo, String block, String roomtime) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.roomNo = roomNo;
        this.block = block;
        this.roomtime = roomtime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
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

    public String getRoomtime() {
        return roomtime;
    }

    public void setRoomtime(String roomtime) {
        this.roomtime = roomtime;
    }

    @Override
    public String toString() {
        return "RoomUser [id=" + id + ", username=" + username + ", role=" + role + ", roomNo=" + roomNo + ", block=" + block + ", roomtime=" + roomtime + "]";
    }
}
