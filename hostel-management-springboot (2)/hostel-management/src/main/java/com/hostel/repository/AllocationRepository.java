package com.hostel.repository;

import com.hostel.model.Allocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AllocationRepository extends JpaRepository<Allocation, Long> {
    List<Allocation> findByStudentId(Long studentId);
    List<Allocation> findByAllocationStatus(String status);
    Optional<Allocation> findByStudentIdAndAllocationStatus(Long studentId, String status);
    boolean existsByStudentIdAndAllocationStatus(Long studentId, String status);
    List<Allocation> findByRoomNumber(int roomNumber);

    @Query("SELECT SUM(a.feesPaid) FROM Allocation a")
    Double sumFeesPaid();

    @Query("SELECT SUM(a.pendingFees) FROM Allocation a")
    Double sumPendingFees();

    long countByAllocationStatus(String status);
}
