package com.hostel.config;

import com.hostel.service.AdminService;
import com.hostel.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private AdminService adminService;

    @Autowired
    private RoomService roomService;

    @Override
    public void run(String... args) {
        // Create default admin (same as original AdminDAO constructor logic)
        adminService.initDefaultAdmin();
        // Create default 40 rooms (same as original initializeDefaultRooms)
        roomService.initDefaultRooms();
    }
}
