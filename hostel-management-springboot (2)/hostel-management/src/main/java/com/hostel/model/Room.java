package com.hostel.model;

import jakarta.persistence.*;

@Entity
@Table(name = "rooms")
public class Room {

    @Id
    private int roomNumber;

    private String blockName;
    private int floorNumber;
    private int totalCapacity;
    private int currentOccupancy = 0;
    private String roomType;
    private boolean isACAvailable;
    private boolean hasAttachedBathroom;
    private double monthlyRent;
    private String status = "Available";

    public Room() {}

    public Room(int roomNumber, String blockName, int floorNumber, int totalCapacity,
                int currentOccupancy, String roomType, boolean isACAvailable,
                boolean hasAttachedBathroom, double monthlyRent, String status) {
        this.roomNumber = roomNumber;
        this.blockName = blockName;
        this.floorNumber = floorNumber;
        this.totalCapacity = totalCapacity;
        this.currentOccupancy = currentOccupancy;
        this.roomType = roomType;
        this.isACAvailable = isACAvailable;
        this.hasAttachedBathroom = hasAttachedBathroom;
        this.monthlyRent = monthlyRent;
        this.status = status;
    }

    public int getRoomNumber()          { return roomNumber; }
    public String getBlockName()        { return blockName; }
    public int getFloorNumber()         { return floorNumber; }
    public int getTotalCapacity()       { return totalCapacity; }
    public int getCurrentOccupancy()    { return currentOccupancy; }
    public String getRoomType()         { return roomType; }
    public boolean isACAvailable()      { return isACAvailable; }
    public boolean isHasAttachedBathroom() { return hasAttachedBathroom; }
    public double getMonthlyRent()      { return monthlyRent; }
    public String getStatus()           { return status; }

    public void setRoomNumber(int roomNumber)             { this.roomNumber = roomNumber; }
    public void setBlockName(String blockName)            { this.blockName = blockName; }
    public void setFloorNumber(int floorNumber)           { this.floorNumber = floorNumber; }
    public void setTotalCapacity(int totalCapacity)       { this.totalCapacity = totalCapacity; }
    public void setCurrentOccupancy(int currentOccupancy) { this.currentOccupancy = currentOccupancy; }
    public void setRoomType(String roomType)              { this.roomType = roomType; }
    public void setACAvailable(boolean isACAvailable)     { this.isACAvailable = isACAvailable; }
    public void setHasAttachedBathroom(boolean v)         { this.hasAttachedBathroom = v; }
    public void setMonthlyRent(double monthlyRent)        { this.monthlyRent = monthlyRent; }
    public void setStatus(String status)                  { this.status = status; }

    @Transient
    public boolean isAvailableRoom() {
        return currentOccupancy < totalCapacity && "Available".equals(status);
    }

    @Transient
    public int getVacancy() {
        return totalCapacity - currentOccupancy;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private int roomNumber, floorNumber, totalCapacity, currentOccupancy;
        private String blockName, roomType, status = "Available";
        private boolean isACAvailable, hasAttachedBathroom;
        private double monthlyRent;

        public Builder roomNumber(int v)           { this.roomNumber = v; return this; }
        public Builder blockName(String v)         { this.blockName = v; return this; }
        public Builder floorNumber(int v)          { this.floorNumber = v; return this; }
        public Builder totalCapacity(int v)        { this.totalCapacity = v; return this; }
        public Builder currentOccupancy(int v)     { this.currentOccupancy = v; return this; }
        public Builder roomType(String v)          { this.roomType = v; return this; }
        public Builder isACAvailable(boolean v)    { this.isACAvailable = v; return this; }
        public Builder hasAttachedBathroom(boolean v){ this.hasAttachedBathroom = v; return this; }
        public Builder monthlyRent(double v)       { this.monthlyRent = v; return this; }
        public Builder status(String v)            { this.status = v; return this; }

        public Room build() {
            return new Room(roomNumber, blockName, floorNumber, totalCapacity,
                    currentOccupancy, roomType, isACAvailable,
                    hasAttachedBathroom, monthlyRent, status);
        }
    }
}
