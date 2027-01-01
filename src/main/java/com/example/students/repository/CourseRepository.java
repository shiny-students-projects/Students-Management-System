package com.example.students.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.students.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
