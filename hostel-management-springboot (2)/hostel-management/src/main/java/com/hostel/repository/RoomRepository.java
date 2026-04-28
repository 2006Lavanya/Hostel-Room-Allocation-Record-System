package com.hostel.repository;

import com.hostel.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoomRepository extends JpaRepository<Room, Integer> {
    List<Room> findByBlockName(String blockName);
    List<Room> findByFloorNumber(int floorNumber);
    List<Room> findByStatus(String status);
    List<Room> findByRoomType(String roomType);

    @Query("SELECT r FROM Room r WHERE r.currentOccupancy < r.totalCapacity AND r.status = 'Available'")
    List<Room> findAvailableRooms();

    long countByStatus(String status);
    long countByBlockName(String blockName);
}
