package com.hostel.service;

import com.hostel.exception.*;
import com.hostel.model.Admin;
import com.hostel.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // ---- Authenticate (same logic as original AdminDAO.authenticate) ----
    public Admin authenticate(String username, String password) {
        return adminRepository.findByUsernameAndPassword(username, password)
                .filter(Admin::isActive)
                .orElseThrow(() -> new AuthenticationException("Invalid credentials or inactive account."));
    }

    // ---- Create default Super Admin if none exists (same as original constructor logic) ----
    public void initDefaultAdmin() {
        if (adminRepository.count() == 0) {
            Admin defaultAdmin = Admin.builder()
                    .username("admin")
                    .password("admin123")
                    .fullName("Super Administrator")
                    .email("admin@hostel.com")
                    .phoneNumber("9999999999")
                    .role("Super Admin")
                    .department("Administration")
                    .dateCreated(LocalDateTime.now().format(FORMATTER))
                    .isActive(true)
                    .build();
            adminRepository.save(defaultAdmin);
            System.out.println("Default admin created => Username: admin | Password: admin123");
        }
    }

    // ---- Add Admin (same as AdminDAO.addAdmin) ----
    public Admin addAdmin(Admin admin) {
        if (adminRepository.existsByUsername(admin.getUsername())) {
            throw new DuplicateResourceException("Username '" + admin.getUsername() + "' already exists.");
        }
        admin.setDateCreated(LocalDateTime.now().format(FORMATTER));
        admin.setActive(true);
        return adminRepository.save(admin);
    }

    // ---- Get all admins ----
    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }

    // ---- Get by username ----
    public Admin getAdminByUsername(String username) {
        return adminRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Admin not found: " + username));
    }

    // ---- Get by ID ----
    public Admin getAdminById(Long id) {
        return adminRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Admin", id));
    }

    // ---- Update Admin ----
    public Admin updateAdmin(Long id, Admin updates) {
        Admin admin = getAdminById(id);
        if (updates.getEmail() != null && !updates.getEmail().isBlank())
            admin.setEmail(updates.getEmail());
        if (updates.getPhoneNumber() != null && !updates.getPhoneNumber().isBlank())
            admin.setPhoneNumber(updates.getPhoneNumber());
        if (updates.getRole() != null && !updates.getRole().isBlank())
            admin.setRole(updates.getRole());
        if (updates.getDepartment() != null && !updates.getDepartment().isBlank())
            admin.setDepartment(updates.getDepartment());
        return adminRepository.save(admin);
    }

    // ---- Change Password ----
    public void changePassword(Long id, String oldPassword, String newPassword) {
        Admin admin = getAdminById(id);
        if (!admin.getPassword().equals(oldPassword)) {
            throw new AuthenticationException("Incorrect current password.");
        }
        admin.setPassword(newPassword);
        adminRepository.save(admin);
    }

    // ---- Force-change password (by Super Admin) ----
    public void forceChangePassword(String username, String newPassword) {
        Admin admin = getAdminByUsername(username);
        admin.setPassword(newPassword);
        adminRepository.save(admin);
    }

    // ---- Toggle active/inactive (same as toggleAdminStatus) ----
    public Admin toggleStatus(Long id, Long currentAdminId) {
        if (id.equals(currentAdminId)) {
            throw new InvalidOperationException("Cannot deactivate your own account.");
        }
        Admin admin = getAdminById(id);
        admin.setActive(!admin.isActive());
        return adminRepository.save(admin);
    }

    // ---- Delete Admin ----
    public void deleteAdmin(Long id, Long currentAdminId) {
        if (id.equals(currentAdminId)) {
            throw new InvalidOperationException("Cannot delete your own account.");
        }
        Admin admin = getAdminById(id);
        adminRepository.delete(admin);
    }

    // ---- Statistics ----
    public long getTotalCount()    { return adminRepository.count(); }
    public long getActiveCount()   { return adminRepository.countByIsActive(true); }
    public long getInactiveCount() { return adminRepository.countByIsActive(false); }
}
