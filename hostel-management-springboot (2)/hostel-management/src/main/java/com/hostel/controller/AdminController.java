package com.hostel.controller;

import com.hostel.exception.AuthenticationException;
import com.hostel.model.Admin;
import com.hostel.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admins")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private AdminService adminService;

    // ---- Login (POST /api/admins/login) ----
    @PostMapping("/login")
    public ResponseEntity<Admin> login(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");
        Admin admin = adminService.authenticate(username, password);
        return ResponseEntity.ok(admin);
    }

    // ---- Get all admins (GET /api/admins) ----
    @GetMapping
    public ResponseEntity<List<Admin>> getAllAdmins() {
        return ResponseEntity.ok(adminService.getAllAdmins());
    }

    // ---- Get by ID (GET /api/admins/{id}) ----
    @GetMapping("/{id}")
    public ResponseEntity<Admin> getAdminById(@PathVariable Long id) {
        return ResponseEntity.ok(adminService.getAdminById(id));
    }

    // ---- Get by username (GET /api/admins/username/{username}) ----
    @GetMapping("/username/{username}")
    public ResponseEntity<Admin> getAdminByUsername(@PathVariable String username) {
        return ResponseEntity.ok(adminService.getAdminByUsername(username));
    }

    // ---- Add new admin (POST /api/admins) ----
    @PostMapping
    public ResponseEntity<Admin> addAdmin(@Valid @RequestBody Admin admin) {
        Admin saved = adminService.addAdmin(admin);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // ---- Update admin (PUT /api/admins/{id}) ----
    @PutMapping("/{id}")
    public ResponseEntity<Admin> updateAdmin(@PathVariable Long id,
                                              @RequestBody Admin updates) {
        return ResponseEntity.ok(adminService.updateAdmin(id, updates));
    }

    // ---- Change own password (PUT /api/admins/{id}/change-password) ----
    @PutMapping("/{id}/change-password")
    public ResponseEntity<Map<String, String>> changePassword(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {
        adminService.changePassword(id, body.get("oldPassword"), body.get("newPassword"));
        return ResponseEntity.ok(Map.of("message", "Password changed successfully."));
    }

    // ---- Force change password by Super Admin (PUT /api/admins/force-password) ----
    @PutMapping("/force-password")
    public ResponseEntity<Map<String, String>> forceChangePassword(@RequestBody Map<String, String> body) {
        adminService.forceChangePassword(body.get("username"), body.get("newPassword"));
        return ResponseEntity.ok(Map.of("message", "Password updated for " + body.get("username")));
    }

    // ---- Toggle active/inactive (PUT /api/admins/{id}/toggle?currentAdminId=1) ----
    @PutMapping("/{id}/toggle")
    public ResponseEntity<Admin> toggleStatus(@PathVariable Long id,
                                               @RequestParam Long currentAdminId) {
        return ResponseEntity.ok(adminService.toggleStatus(id, currentAdminId));
    }

    // ---- Delete admin (DELETE /api/admins/{id}?currentAdminId=1) ----
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteAdmin(@PathVariable Long id,
                                                            @RequestParam Long currentAdminId) {
        adminService.deleteAdmin(id, currentAdminId);
        return ResponseEntity.ok(Map.of("message", "Admin deleted successfully."));
    }

    // ---- Statistics ----
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        return ResponseEntity.ok(Map.of(
                "total",    adminService.getTotalCount(),
                "active",   adminService.getActiveCount(),
                "inactive", adminService.getInactiveCount()
        ));
    }
}
