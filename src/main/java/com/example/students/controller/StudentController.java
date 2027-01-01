package com.example.students.controller;

import java.util.List;


import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.example.students.entity.Students;
import com.example.students.service.StudentsService;

@RestController
@CrossOrigin(origins = {"http://localhost:3000", "http://127.0.0.1:3000"})
@RequestMapping("/api/students")
public class StudentController {

    private final StudentsService studentService;

    public StudentController(StudentsService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public Students addStudent(@Valid @RequestBody Students student) {
        return studentService.addStudent(student);
    }

    @GetMapping
    public List<Students> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/sort")
    public List<Students> getStudentsSortedByName() {
        return studentService.getStudentsSortedByName();
    }

    @GetMapping("/search")
    public List<Students> searchStudentsByName(@RequestParam String name) {
        return studentService.searchStudentsByName(name);
    }

    @GetMapping("/search/course")
    public List<Students> searchStudentsByCourseName(@RequestParam String courseName) {
        return studentService.searchStudentsByCourseName(courseName);
    }

    // Search Student By Email
    @GetMapping("/search/email")
    public List<Students> searchStudentsByEmail(@RequestParam String email) {
        return studentService.searchStudentsByEmail(email);
    }
    
 // Search Student By Phone
    @GetMapping("/search/phone")
    public List<Students> searchStudentsByPhone(@RequestParam String phone) {
        return studentService.searchStudentsByPhone(phone);
    }

    @GetMapping("/page")
    public Page<Students> getStudentsByPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        return studentService.getStudentsByPage(page, size);
    }

    @GetMapping("/{id:\\d+}")
    public Students getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    @PutMapping("/{id}")
    public Students updateStudent(@PathVariable Long id,
            @Valid @RequestBody Students student) {
        return studentService.updateStudent(id, student);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok("Student deleted successfully");
    }
    
 // Get Total Student Count
    @GetMapping("/count")
    public long getTotalStudentCount() {
        return studentService.getTotalStudentCount();
    }
}