package com.hostel.controller;

import com.hostel.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "*")
public class ReportController {

    @Autowired
    private ReportService reportService;

    // ---- General Statistics ----
    @GetMapping("/statistics")
    public ResponseEntity<Map<String, Object>> getGeneralStatistics() {
        return ResponseEntity.ok(reportService.getGeneralStatistics());
    }

    // ---- Financial Summary ----
    @GetMapping("/financial")
    public ResponseEntity<Map<String, Object>> getFinancialSummary() {
        return ResponseEntity.ok(reportService.getFinancialSummary());
    }

    // ---- Department Distribution ----
    @GetMapping("/departments")
    public ResponseEntity<Map<String, Object>> getDepartmentDistribution() {
        return ResponseEntity.ok(reportService.getDepartmentDistribution());
    }

    // ---- Block Distribution ----
    @GetMapping("/blocks")
    public ResponseEntity<Map<String, Object>> getBlockDistribution() {
        return ResponseEntity.ok(reportService.getBlockDistribution());
    }

    // ---- Admin Report ----
    @GetMapping("/admins")
    public ResponseEntity<Map<String, Object>> getAdminReport() {
        return ResponseEntity.ok(reportService.getAdminReport());
    }

    // ---- Full Report ----
    @GetMapping("/full")
    public ResponseEntity<Map<String, Object>> getFullReport() {
        return ResponseEntity.ok(reportService.getFullReport());
    }
}
