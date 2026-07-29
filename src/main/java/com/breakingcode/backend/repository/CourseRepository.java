package com.breakingcode.backend.repository;

import com.breakingcode.backend.entity.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {
    Page<Course> findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
            String keyword,
            String description,
            Pageable pageable
    );
}