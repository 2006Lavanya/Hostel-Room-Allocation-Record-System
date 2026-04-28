package com.hostel.service;

import com.hostel.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ReportService {

    @Autowired private AdminService adminService;
    @Autowired private StudentService studentService;
    @Autowired private RoomService roomService;
    @Autowired private AllocationService allocationService;

    // ---- General Statistics (same as showGeneralStatistics) ----
    public Map<String, Object> getGeneralStatistics() {
        Map<String, Object> stats = new LinkedHashMap<>();
        stats.put("totalStudents",      studentService.getTotalCount());
        stats.put("totalAdmins",        adminService.getTotalCount());
        stats.put("totalRooms",         roomService.getTotalCount());
        stats.put("availableRooms",     roomService.getAvailableCount());
        stats.put("fullRooms",          roomService.getFullCount());
        stats.put("maintenanceRooms",   roomService.getMaintenanceCount());
        stats.put("activeAllocations",  allocationService.getActiveCount());
        stats.put("vacatedAllocations", allocationService.getVacatedCount());
        stats.put("waitingListSize",    allocationService.getWaitingListSize());
        stats.put("departments",        studentService.getAllDepartments());
        stats.put("totalDepartments",   studentService.getAllDepartments().size());

        int cap = roomService.getTotalCapacity();
        int occ = roomService.getTotalOccupancy();
        stats.put("totalCapacity",  cap);
        stats.put("totalOccupancy", occ);
        stats.put("occupancyRate",  cap > 0 ? String.format("%.1f%%", (occ * 100.0 / cap)) : "0%");
        return stats;
    }

    // ---- Financial Summary (same as showFinancialSummary) ----
    public Map<String, Object> getFinancialSummary() {
        Map<String, Object> fin = new LinkedHashMap<>();
        double collected = allocationService.getTotalCollected();
        double pending   = allocationService.getTotalPending();

        // Projected monthly revenue from occupied rooms
        double monthly = roomService.getAllRooms().stream()
                .filter(r -> r.getCurrentOccupancy() > 0)
                .mapToDouble(r -> r.getMonthlyRent() * r.getCurrentOccupancy())
                .sum();

        fin.put("totalCollected",      collected);
        fin.put("totalPending",        pending);
        fin.put("expectedTotal",       collected + pending);
        fin.put("projectedMonthly",    monthly);
        fin.put("projectedYearly",     monthly * 12);
        return fin;
    }

    // ---- Department distribution (same as showDepartmentDistribution) ----
    public Map<String, Object> getDepartmentDistribution() {
        Map<String, List<Student>> byDept = studentService.groupByDepartment();
        Map<String, Object> result = new LinkedHashMap<>();
        byDept.forEach((dept, students) -> {
            Map<String, Object> deptData = new LinkedHashMap<>();
            deptData.put("count", students.size());
            // year-wise breakdown
            Map<Integer, Long> yearWise = new LinkedHashMap<>();
            students.forEach(s -> yearWise.merge(s.getYearOfStudy(), 1L, Long::sum));
            deptData.put("yearWise", yearWise);
            result.put(dept, deptData);
        });
        return result;
    }

    // ---- Block distribution (same as showBlockDistribution) ----
    public Map<String, Object> getBlockDistribution() {
        Map<String, List<Room>> byBlock = roomService.getBlockDistribution();
        Map<String, Object> result = new LinkedHashMap<>();
        byBlock.forEach((block, rooms) -> {
            Map<String, Object> blockData = new LinkedHashMap<>();
            long occupied   = rooms.stream().filter(r -> r.getCurrentOccupancy() > 0).count();
            long singleRooms = rooms.stream().filter(r -> "Single".equals(r.getRoomType())).count();
            long doubleRooms = rooms.stream().filter(r -> "Double".equals(r.getRoomType())).count();
            blockData.put("totalRooms",  rooms.size());
            blockData.put("occupied",    occupied);
            blockData.put("vacant",      rooms.size() - occupied);
            blockData.put("singleRooms", singleRooms);
            blockData.put("doubleRooms", doubleRooms);
            result.put(block, blockData);
        });
        return result;
    }

    // ---- Admin report (same as showAdminReport) ----
    public Map<String, Object> getAdminReport() {
        Map<String, Object> report = new LinkedHashMap<>();
        report.put("admins",        adminService.getAllAdmins());
        report.put("totalAdmins",   adminService.getTotalCount());
        report.put("activeAdmins",  adminService.getActiveCount());
        report.put("inactiveAdmins",adminService.getInactiveCount());
        return report;
    }

    // ---- Full system summary ----
    public Map<String, Object> getFullReport() {
        Map<String, Object> report = new LinkedHashMap<>();
        report.put("statistics",    getGeneralStatistics());
        report.put("financial",     getFinancialSummary());
        report.put("departments",   getDepartmentDistribution());
        report.put("blocks",        getBlockDistribution());
        report.put("adminReport",   getAdminReport());
        return report;
    }
}
