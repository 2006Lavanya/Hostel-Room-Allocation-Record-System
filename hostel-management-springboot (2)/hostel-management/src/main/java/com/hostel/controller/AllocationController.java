package com.hostel.controller;

import com.hostel.model.Allocation;
import com.hostel.service.AllocationService;
import com.hostel.service.RoomService;
import com.hostel.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/allocations")
@CrossOrigin(origins = "*")
public class AllocationController {

    @Autowired
    private AllocationService allocationService;

    @Autowired
    private StudentService studentService;

    @Autowired
    private RoomService roomService;

    // ---- Get all allocations (GET /api/allocations) ----
    @GetMapping
    public ResponseEntity<List<Allocation>> getAllAllocations() {
        return ResponseEntity.ok(allocationService.getAllAllocations());
    }

    // ---- Get active allocations (GET /api/allocations/active) ----
    @GetMapping("/active")
    public ResponseEntity<List<Allocation>> getActiveAllocations() {
        return ResponseEntity.ok(allocationService.getActiveAllocations());
    }

    // ---- Get by ID (GET /api/allocations/{id}) ----
    @GetMapping("/{id}")
    public ResponseEntity<Allocation> getAllocationById(@PathVariable Long id) {
        return ResponseEntity.ok(allocationService.getAllocationById(id));
    }

    // ---- Student allocation history (GET /api/allocations/student/{studentId}) ----
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<Allocation>> getStudentHistory(@PathVariable Long studentId) {
        return ResponseEntity.ok(allocationService.getStudentAllocationHistory(studentId));
    }

    // ---- Active allocation for student (GET /api/allocations/student/{studentId}/active) ----
    @GetMapping("/student/{studentId}/active")
    public ResponseEntity<Allocation> getActiveForStudent(@PathVariable Long studentId) {
        return allocationService.getActiveAllocation(studentId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ---- Allocate room (POST /api/allocations) ----
    @PostMapping
    public ResponseEntity<Allocation> allocateRoom(@RequestBody Map<String, Object> body) {
        Long studentId    = Long.parseLong(body.get("studentId").toString());
        int  roomNumber   = Integer.parseInt(body.get("roomNumber").toString());
        String academicYear = body.get("academicYear").toString();
        String semester     = body.get("semester").toString();
        Allocation alloc = allocationService.allocateRoom(studentId, roomNumber, academicYear, semester);
        return ResponseEntity.status(HttpStatus.CREATED).body(alloc);
    }

    // ---- Vacate room (PUT /api/allocations/vacate/{studentId}) ----
    @PutMapping("/vacate/{studentId}")
    public ResponseEntity<Allocation> vacateRoom(@PathVariable Long studentId) {
        return ResponseEntity.ok(allocationService.vacateRoom(studentId));
    }

    // ---- Record payment (PUT /api/allocations/payment/{studentId}) ----
    @PutMapping("/payment/{studentId}")
    public ResponseEntity<Allocation> recordPayment(@PathVariable Long studentId,
                                                     @RequestBody Map<String, Object> body) {
        double amount = Double.parseDouble(body.get("amount").toString());
        return ResponseEntity.ok(allocationService.recordPayment(studentId, amount));
    }

    // ---- Fee details for student (GET /api/allocations/fees/{studentId}) ----
    @GetMapping("/fees/{studentId}")
    public ResponseEntity<Map<String, Object>> getFeeDetails(@PathVariable Long studentId) {
        Optional<Allocation> optAlloc = allocationService.getActiveAllocation(studentId);
        if (optAlloc.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Allocation alloc = optAlloc.get();
        var room = roomService.getRoomByNumber(alloc.getRoomNumber());
        double total   = room.getMonthlyRent() * 6;
        double paid    = alloc.getFeesPaid();
        double pending = Math.max(0, total - paid);

        return ResponseEntity.ok(Map.of(
                "studentId",     studentId,
                "studentName",   studentService.getStudentById(studentId).getName(),
                "roomNumber",    alloc.getRoomNumber(),
                "monthlyRent",   room.getMonthlyRent(),
                "totalFor6Mo",   total,
                "paid",          paid,
                "pending",       pending,
                "status",        pending <= 0 ? "Fully Paid" : "Partial Payment"
        ));
    }

    // ---- Waiting List ----
    @GetMapping("/waiting")
    public ResponseEntity<List<Allocation>> getWaitingList() {
        return ResponseEntity.ok(allocationService.getWaitingList());
    }

    @PostMapping("/waiting/{studentId}")
    public ResponseEntity<Allocation> addToWaiting(@PathVariable Long studentId) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(allocationService.addToWaitingList(studentId));
    }

    @PostMapping("/waiting/process-next")
    public ResponseEntity<Map<String, Object>> processNext() {
        Allocation next = allocationService.processNextInWaitingList();
        return ResponseEntity.ok(Map.of(
                "message",    "Processed student ID: " + next.getStudentId(),
                "remaining",  allocationService.getWaitingListSize()
        ));
    }

    @DeleteMapping("/waiting/clear")
    public ResponseEntity<Map<String, String>> clearWaiting() {
        allocationService.clearWaitingList();
        return ResponseEntity.ok(Map.of("message", "Waiting list cleared."));
    }

    // ---- Statistics ----
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        return ResponseEntity.ok(Map.of(
                "active",        allocationService.getActiveCount(),
                "vacated",       allocationService.getVacatedCount(),
                "waiting",       allocationService.getWaitingListSize(),
                "totalCollected",allocationService.getTotalCollected(),
                "totalPending",  allocationService.getTotalPending()
        ));
    }
}
