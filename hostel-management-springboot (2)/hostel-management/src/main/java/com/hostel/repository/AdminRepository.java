package com.hostel.repository;

import com.hostel.model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {
    Optional<Admin> findByUsername(String username);
    Optional<Admin> findByUsernameAndPassword(String username, String password);
    List<Admin> findByIsActive(boolean isActive);
    boolean existsByUsername(String username);
    long countByIsActive(boolean isActive);
}
