package com.hostel.controller;

import com.hostel.model.Room;
import com.hostel.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/rooms")
@CrossOrigin(origins = "*")
public class RoomController {

    @Autowired
    private RoomService roomService;

    // ---- Get all rooms (GET /api/rooms) ----
    @GetMapping
    public ResponseEntity<List<Room>> getAllRooms() {
        return ResponseEntity.ok(roomService.getAllRooms());
    }

    // ---- Get room by number (GET /api/rooms/{roomNumber}) ----
    @GetMapping("/{roomNumber}")
    public ResponseEntity<Room> getRoomByNumber(@PathVariable int roomNumber) {
        return ResponseEntity.ok(roomService.getRoomByNumber(roomNumber));
    }

    // ---- Available rooms (GET /api/rooms/available) ----
    @GetMapping("/available")
    public ResponseEntity<List<Room>> getAvailableRooms() {
        return ResponseEntity.ok(roomService.getAvailableRooms());
    }

    // ---- Rooms by block (GET /api/rooms/block/{blockName}) ----
    @GetMapping("/block/{blockName}")
    public ResponseEntity<List<Room>> getRoomsByBlock(@PathVariable String blockName) {
        return ResponseEntity.ok(roomService.getRoomsByBlock(blockName));
    }

    // ---- Rooms by floor (GET /api/rooms/floor/{floor}) ----
    @GetMapping("/floor/{floor}")
    public ResponseEntity<List<Room>> getRoomsByFloor(@PathVariable int floor) {
        return ResponseEntity.ok(roomService.getRoomsByFloor(floor));
    }

    // ---- Update room status (PUT /api/rooms/{roomNumber}/status) ----
    @PutMapping("/{roomNumber}/status")
    public ResponseEntity<Room> updateRoomStatus(@PathVariable int roomNumber,
                                                  @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(roomService.updateRoomStatus(roomNumber, body.get("status")));
    }

    // ---- Block distribution (GET /api/rooms/blocks) ----
    @GetMapping("/blocks")
    public ResponseEntity<Map<String, List<Room>>> getBlockDistribution() {
        return ResponseEntity.ok(roomService.getBlockDistribution());
    }

    // ---- Statistics (GET /api/rooms/stats) ----
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        return ResponseEntity.ok(Map.of(
                "total",       roomService.getTotalCount(),
                "available",   roomService.getAvailableCount(),
                "full",        roomService.getFullCount(),
                "maintenance", roomService.getMaintenanceCount(),
                "capacity",    roomService.getTotalCapacity(),
                "occupancy",   roomService.getTotalOccupancy()
        ));
    }
}
