package com.example.students.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import com.example.students.entity.Students;
import com.example.students.entity.Course;
import com.example.students.repository.StudentsRepository;
import com.example.students.repository.CourseRepository;

@Service
public class StudentsService {

    private final StudentsRepository studentsRepository;
    private final CourseRepository courseRepository;

    public StudentsService(StudentsRepository studentsRepository,
            CourseRepository courseRepository) {
        this.studentsRepository = studentsRepository;
        this.courseRepository = courseRepository;
    }

    public Students addStudent(Students student) {
    	
    	if (studentsRepository.existsByEmail(student.getEmail())) {
    	    throw new RuntimeException("Email already exists");
    	}
        if (student.getCourse() != null) {
            Course course = courseRepository.findById(student.getCourse().getId())
                    .orElseThrow(() -> new RuntimeException("Course not found"));
            student.setCourse(course);
        }
        return studentsRepository.save(student);
    }

    public List<Students> getAllStudents() {
        return studentsRepository.findAll();
    }

    public List<Students> searchStudentsByName(String name) {
        return studentsRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Students> searchStudentsByCourseName(String courseName) {
        return studentsRepository.findByCourse_CourseNameContainingIgnoreCase(courseName);
    }

    public List<Students> getStudentsSortedByName() {
        return studentsRepository.findAllByOrderByNameAsc();
    }

    // Search Student By Email
    public List<Students> searchStudentsByEmail(String email) {
        return studentsRepository.findByEmailContainingIgnoreCase(email);
    }
    
 // Search Student By Phone
    public List<Students> searchStudentsByPhone(String phone) {
        return studentsRepository.findByPhoneContaining(phone);
    }

    public Page<Students> getStudentsByPage(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return studentsRepository.findAll(pageable);
    }

    public Students getStudentById(Long id) {
        return studentsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    public Students updateStudent(Long id, Students students) {
        Students existingStudent = getStudentById(id);
        
           if
        (studentsRepository.existsByEmailAndIdNot(students.getEmail(), id)) {
            throw new RuntimeException("Email already exists");
        }
           if (studentsRepository.existsByPhoneAndIdNot(students.getPhone(), id)) {
        	    throw new RuntimeException("Phone number already exists");
        	}
        
        existingStudent.setName(students.getName());
        existingStudent.setEmail(students.getEmail());
        existingStudent.setPhone(students.getPhone());

        if (students.getCourse() != null) {
            Course course = courseRepository.findById(students.getCourse().getId())
                    .orElseThrow(() -> new RuntimeException("Course not found"));
            existingStudent.setCourse(course);
        }
        return studentsRepository.save(existingStudent);
    }

    public void deleteStudent(Long id) {
        Students student = getStudentById(id);
        studentsRepository.delete(student);
    }
    
 // Get Total Student Count
    public long getTotalStudentCount() {
        return studentsRepository.count();
    }
}