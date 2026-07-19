package com.breakingcode.backend.repository;

import com.breakingcode.backend.entity.Course;
import com.breakingcode.backend.entity.Section;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Arrays;
import java.util.List;

public interface SectionRepository extends JpaRepository<Section, Long> {
    List<Section> findByCourseOrderByDisplayOrderAsc(Course course);
}