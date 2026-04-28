package com.hostel.service;

import com.hostel.exception.*;
import com.hostel.model.Student;
import com.hostel.repository.AllocationRepository;
import com.hostel.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private AllocationRepository allocationRepository;

    // ---- Add Student (same logic as StudentDAO.addStudent) ----
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    // ---- Get all students ----
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // ---- Get by ID ----
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", id));
    }

    // ---- Search by name (same as StudentDAO.searchByName) ----
    public List<Student> searchByName(String name) {
        return studentRepository.findByNameContainingIgnoreCase(name);
    }

    // ---- Search by department (same as StudentDAO.searchByDepartment) ----
    public List<Student> searchByDepartment(String department) {
        return studentRepository.findByDepartmentIgnoreCase(department);
    }

    // ---- Search by ID or Name or Department (same as searchStudent combined) ----
    public List<Student> search(String keyword) {
        try {
            long id = Long.parseLong(keyword);
            Student s = studentRepository.findById(id).orElse(null);
            return s != null ? List.of(s) : Collections.emptyList();
        } catch (NumberFormatException e) {
            List<Student> byName = studentRepository.findByNameContainingIgnoreCase(keyword);
            if (!byName.isEmpty()) return byName;
            return studentRepository.findByDepartmentIgnoreCase(keyword);
        }
    }

    // ---- Update Student (same as updateStudent) ----
    public Student updateStudent(Long id, Student updates) {
        Student student = getStudentById(id);
        if (updates.getPhoneNumber() != null && !updates.getPhoneNumber().isBlank())
            student.setPhoneNumber(updates.getPhoneNumber());
        if (updates.getEmail() != null && !updates.getEmail().isBlank())
            student.setEmail(updates.getEmail());
        if (updates.getAddress() != null && !updates.getAddress().isBlank())
            student.setAddress(updates.getAddress());
        return studentRepository.save(student);
    }

    // ---- Delete Student (same check: no active allocation) ----
    public void deleteStudent(Long id) {
        getStudentById(id); // throws if not found
        boolean hasActive = allocationRepository.existsByStudentIdAndAllocationStatus(id, "Active");
        if (hasActive) {
            throw new InvalidOperationException("Cannot delete student with an active room allocation.");
        }
        studentRepository.deleteById(id);
    }

    // ---- Group by Department (same as StudentDAO.groupByDepartment) ----
    public Map<String, List<Student>> groupByDepartment() {
        return studentRepository.findAll().stream()
                .collect(Collectors.groupingBy(Student::getDepartment));
    }

    // ---- Get all distinct departments (same as departmentSet) ----
    public Set<String> getAllDepartments() {
        return studentRepository.findAll().stream()
                .map(Student::getDepartment)
                .collect(Collectors.toCollection(TreeSet::new));
    }

    // ---- Statistics ----
    public long getTotalCount() {
        return studentRepository.count();
    }
}
