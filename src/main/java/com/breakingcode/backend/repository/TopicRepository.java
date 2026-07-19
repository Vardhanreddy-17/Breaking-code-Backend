package com.breakingcode.backend.repository;

import com.breakingcode.backend.entity.Course;
import com.breakingcode.backend.entity.Section;
import com.breakingcode.backend.entity.Topic;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TopicRepository extends JpaRepository<Topic, Long> {
    List<Topic> findBySectionOrderByDisplayOrderAsc(Section section);
    long countBySectionCourse(Course course);
}