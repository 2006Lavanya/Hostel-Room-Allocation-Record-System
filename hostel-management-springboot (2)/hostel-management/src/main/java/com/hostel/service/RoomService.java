package com.hostel.service;

import com.hostel.exception.*;
import com.hostel.model.Room;
import com.hostel.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class RoomService {

    @Autowired
    private RoomRepository roomRepository;

    // ---- Initialize default 40 rooms (same as initializeDefaultRooms) ----
    public void initDefaultRooms() {
        if (roomRepository.count() == 0) {
            // Block A: rooms 101-120, Double, no AC, attached bathroom, Rs.5000
            for (int i = 101; i <= 120; i++) {
                Room room = Room.builder()
                        .roomNumber(i)
                        .blockName("A")
                        .floorNumber((i % 4) + 1)
                        .totalCapacity(4)
                        .currentOccupancy(0)
                        .roomType("Double")
                        .isACAvailable(false)
                        .hasAttachedBathroom(true)
                        .monthlyRent(5000.0)
                        .status("Available")
                        .build();
                roomRepository.save(room);
            }
            // Block B: rooms 201-220, Single, AC, attached bathroom, Rs.8000
            for (int i = 201; i <= 220; i++) {
                Room room = Room.builder()
                        .roomNumber(i)
                        .blockName("B")
                        .floorNumber((i % 4) + 1)
                        .totalCapacity(2)
                        .currentOccupancy(0)
                        .roomType("Single")
                        .isACAvailable(true)
                        .hasAttachedBathroom(true)
                        .monthlyRent(8000.0)
                        .status("Available")
                        .build();
                roomRepository.save(room);
            }
            System.out.println("Default rooms initialized (40 rooms)");
        }
    }

    // ---- Get all rooms (same as viewAllRooms) ----
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    // ---- Get room by number ----
    public Room getRoomByNumber(int roomNumber) {
        return roomRepository.findById(roomNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found: " + roomNumber));
    }

    // ---- Get available rooms (same as viewAvailableRooms) ----
    public List<Room> getAvailableRooms() {
        return roomRepository.findAvailableRooms();
    }

    // ---- Get rooms by block (same as viewRoomsByBlock) ----
    public List<Room> getRoomsByBlock(String blockName) {
        return roomRepository.findByBlockName(blockName.toUpperCase());
    }

    // ---- Get rooms by floor (same as viewRoomsByFloor) ----
    public List<Room> getRoomsByFloor(int floor) {
        return roomRepository.findByFloorNumber(floor);
    }

    // ---- Update room status (same as updateRoomStatus) ----
    public Room updateRoomStatus(int roomNumber, String status) {
        if (!List.of("Available", "Full", "Maintenance").contains(status)) {
            throw new InvalidOperationException("Invalid status. Use: Available, Full, or Maintenance.");
        }
        Room room = getRoomByNumber(roomNumber);
        room.setStatus(status);
        return roomRepository.save(room);
    }

    // ---- Internal: increment/decrement occupancy during allocation ----
    public void incrementOccupancy(int roomNumber) {
        Room room = getRoomByNumber(roomNumber);
        room.setCurrentOccupancy(room.getCurrentOccupancy() + 1);
        if (room.getCurrentOccupancy() >= room.getTotalCapacity()) {
            room.setStatus("Full");
        }
        roomRepository.save(room);
    }

    public void decrementOccupancy(int roomNumber) {
        Room room = getRoomByNumber(roomNumber);
        int newOcc = Math.max(0, room.getCurrentOccupancy() - 1);
        room.setCurrentOccupancy(newOcc);
        room.setStatus("Available");
        roomRepository.save(room);
    }

    // ---- Block-wise distribution (same as showBlockDistribution) ----
    public Map<String, List<Room>> getBlockDistribution() {
        return roomRepository.findAll().stream()
                .collect(Collectors.groupingBy(Room::getBlockName));
    }

    // ---- Statistics ----
    public long getTotalCount()     { return roomRepository.count(); }
    public long getAvailableCount() { return roomRepository.countByStatus("Available"); }
    public long getFullCount()      { return roomRepository.countByStatus("Full"); }
    public long getMaintenanceCount(){ return roomRepository.countByStatus("Maintenance"); }
    public int  getTotalCapacity()  { return roomRepository.findAll().stream().mapToInt(Room::getTotalCapacity).sum(); }
    public int  getTotalOccupancy() { return roomRepository.findAll().stream().mapToInt(Room::getCurrentOccupancy).sum(); }
}
