package com.hostel.controller;

import com.hostel.model.Student;
import com.hostel.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // ---- Get all students (GET /api/students) ----
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    // ---- Get student by ID (GET /api/students/{id}) ----
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    // ---- Search (GET /api/students/search?keyword=...) ----
    @GetMapping("/search")
    public ResponseEntity<List<Student>> search(@RequestParam String keyword) {
        return ResponseEntity.ok(studentService.search(keyword));
    }

    // ---- Search by department (GET /api/students/department/{dept}) ----
    @GetMapping("/department/{dept}")
    public ResponseEntity<List<Student>> getByDepartment(@PathVariable String dept) {
        return ResponseEntity.ok(studentService.searchByDepartment(dept));
    }

    // ---- Add student (POST /api/students) ----
    @PostMapping
    public ResponseEntity<Student> addStudent(@Valid @RequestBody Student student) {
        Student saved = studentService.addStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // ---- Update student (PUT /api/students/{id}) ----
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id,
                                                  @RequestBody Student updates) {
        return ResponseEntity.ok(studentService.updateStudent(id, updates));
    }

    // ---- Delete student (DELETE /api/students/{id}) ----
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok(Map.of("message", "Student deleted successfully."));
    }

    // ---- All departments (GET /api/students/departments) ----
    @GetMapping("/departments")
    public ResponseEntity<Set<String>> getAllDepartments() {
        return ResponseEntity.ok(studentService.getAllDepartments());
    }

    // ---- Department distribution (GET /api/students/group-by-department) ----
    @GetMapping("/group-by-department")
    public ResponseEntity<Map<String, List<Student>>> groupByDepartment() {
        return ResponseEntity.ok(studentService.groupByDepartment());
    }

    // ---- Count (GET /api/students/count) ----
    @GetMapping("/count")
    public ResponseEntity<Map<String, Long>> getCount() {
        return ResponseEntity.ok(Map.of("total", studentService.getTotalCount()));
    }
}
