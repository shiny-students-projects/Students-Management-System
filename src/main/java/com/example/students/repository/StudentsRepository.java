package com.example.students.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.students.entity.Students;

public interface StudentsRepository extends JpaRepository<Students, Long> {

    // Search Student By Name
    List<Students> findByNameContainingIgnoreCase(String name);

    // Search Students By Course Name
    List<Students> findByCourse_CourseNameContainingIgnoreCase(String courseName);

    // Sort Students By Name
    List<Students> findAllByOrderByNameAsc();

    // Search Student By Email
    List<Students> findByEmailContainingIgnoreCase(String email);
    
 // Search Student By Phone
    List<Students> findByPhoneContaining(String phone);
    
    long count();
    
    boolean existsByEmail(String email);
    
    boolean existsByEmailAndIdNot(String email, Long id);
    
    boolean existsByPhone(String phone);

    boolean existsByPhoneAndIdNot(String phone, Long id);
}