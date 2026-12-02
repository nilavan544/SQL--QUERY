package com.example.springdemoproject1.repository;

import com.example.springdemoproject1.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
