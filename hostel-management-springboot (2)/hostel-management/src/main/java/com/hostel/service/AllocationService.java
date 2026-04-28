package com.hostel.service;

import com.hostel.exception.*;
import com.hostel.model.Allocation;
import com.hostel.model.Room;
import com.hostel.model.Student;
import com.hostel.repository.AllocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.Queue;

@Service
public class AllocationService {

    @Autowired
    private AllocationRepository allocationRepository;

    @Autowired
    private StudentService studentService;

    @Autowired
    private RoomService roomService;

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // In-memory waiting list (same as original Queue<Allocation> waitingList)
    private final Queue<Allocation> waitingList = new LinkedList<>();

    // ---- Allocate Room (same logic as allocateRoom) ----
    public Allocation allocateRoom(Long studentId, int roomNumber,
                                   String academicYear, String semester) {
        // Validate student exists
        Student student = studentService.getStudentById(studentId);

        // Check student doesn't already have active allocation
        if (allocationRepository.existsByStudentIdAndAllocationStatus(studentId, "Active")) {
            throw new InvalidOperationException("Student '" + student.getName() +
                    "' already has an active room allocation.");
        }

        // Validate room is available
        Room room = roomService.getRoomByNumber(roomNumber);
        if (!room.isAvailableRoom()) {
            throw new RoomNotAvailableException(roomNumber);
        }

        String now = LocalDateTime.now().format(FORMATTER);
        Allocation allocation = Allocation.builder()
                .studentId(studentId)
                .roomNumber(roomNumber)
                .allocationDate(now)
                .vacateDate("")
                .academicYear(academicYear)
                .semester(semester)
                .feesPaid(room.getMonthlyRent())   // first month paid on allocation
                .pendingFees(0.0)
                .allocationStatus("Active")
                .build();

        allocationRepository.save(allocation);

        // Update room occupancy
        roomService.incrementOccupancy(roomNumber);

        return allocation;
    }

    // ---- Vacate Room (same logic as vacateRoom) ----
    public Allocation vacateRoom(Long studentId) {
        Allocation active = allocationRepository
                .findByStudentIdAndAllocationStatus(studentId, "Active")
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No active allocation found for student ID: " + studentId));

        active.setVacateDate(LocalDateTime.now().format(FORMATTER));
        active.setAllocationStatus("Vacated");
        allocationRepository.save(active);

        // Free the room
        roomService.decrementOccupancy(active.getRoomNumber());

        // Process next in waiting list (same as original logic)
        if (!waitingList.isEmpty()) {
            Allocation next = waitingList.peek();
            System.out.println("Student ID " + next.getStudentId() +
                    " from waiting list can now be allocated a room.");
        }

        return active;
    }

    // ---- Get active allocations ----
    public List<Allocation> getActiveAllocations() {
        return allocationRepository.findByAllocationStatus("Active");
    }

    // ---- Get allocation history for a student ----
    public List<Allocation> getStudentAllocationHistory(Long studentId) {
        studentService.getStudentById(studentId); // validates student exists
        return allocationRepository.findByStudentId(studentId);
    }

    // ---- Get all allocations ----
    public List<Allocation> getAllAllocations() {
        return allocationRepository.findAll();
    }

    // ---- Get allocation by ID ----
    public Allocation getAllocationById(Long id) {
        return allocationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Allocation", id));
    }

    // ---- Fee Payment (same as feeManagement payment logic) ----
    public Allocation recordPayment(Long studentId, double paymentAmount) {
        Allocation active = allocationRepository
                .findByStudentIdAndAllocationStatus(studentId, "Active")
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No active allocation found for student ID: " + studentId));

        Room room = roomService.getRoomByNumber(active.getRoomNumber());
        double total   = room.getMonthlyRent() * 6;  // 6 months total (same as original)
        double newPaid = active.getFeesPaid() + paymentAmount;
        active.setFeesPaid(newPaid);
        active.setPendingFees(Math.max(0, total - newPaid));
        return allocationRepository.save(active);
    }

    // ---- Get fee details for student ----
    public Optional<Allocation> getActiveAllocation(Long studentId) {
        return allocationRepository.findByStudentIdAndAllocationStatus(studentId, "Active");
    }

    // ==================== WAITING LIST (Queue-based, same as original) ====================

    public Allocation addToWaitingList(Long studentId) {
        Student student = studentService.getStudentById(studentId);

        String now = LocalDateTime.now().format(FORMATTER);
        Allocation w = Allocation.builder()
                .studentId(studentId)
                .roomNumber(0)
                .allocationDate(now)
                .vacateDate("")
                .academicYear("Waiting")
                .semester("Waiting")
                .feesPaid(0.0)
                .pendingFees(0.0)
                .allocationStatus("Waiting")
                .build();

        allocationRepository.save(w);
        waitingList.add(w);
        return w;
    }

    public List<Allocation> getWaitingList() {
        return allocationRepository.findByAllocationStatus("Waiting");
    }

    public Allocation processNextInWaitingList() {
        if (waitingList.isEmpty()) {
            throw new InvalidOperationException("Waiting list is empty.");
        }
        return waitingList.poll();
    }

    public void clearWaitingList() {
        waitingList.clear();
        List<Allocation> waiting = allocationRepository.findByAllocationStatus("Waiting");
        for (Allocation w : waiting) {
            w.setAllocationStatus("Cancelled");
            allocationRepository.save(w);
        }
    }

    public int getWaitingListSize() {
        return waitingList.size();
    }

    // ---- Statistics ----
    public long getActiveCount()   { return allocationRepository.countByAllocationStatus("Active"); }
    public long getVacatedCount()  { return allocationRepository.countByAllocationStatus("Vacated"); }
    public double getTotalCollected() {
        Double v = allocationRepository.sumFeesPaid();
        return v != null ? v : 0.0;
    }
    public double getTotalPending() {
        Double v = allocationRepository.sumPendingFees();
        return v != null ? v : 0.0;
    }
}
