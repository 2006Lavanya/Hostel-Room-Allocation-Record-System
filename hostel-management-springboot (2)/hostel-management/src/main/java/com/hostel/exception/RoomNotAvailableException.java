package com.hostel.exception;
public class RoomNotAvailableException extends RuntimeException {
    public RoomNotAvailableException(String message) { super(message); }
    public RoomNotAvailableException(int roomNumber) {
        super("Room " + roomNumber + " is not available for allocation.");
    }
}
