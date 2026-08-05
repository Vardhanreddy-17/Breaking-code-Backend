package com.breakingcode.backend.repository;

import com.breakingcode.backend.entity.Course;
import com.breakingcode.backend.entity.Topic;
import com.breakingcode.backend.entity.User;
import com.breakingcode.backend.entity.UserProgress;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public interface UserProgressRepository extends JpaRepository<UserProgress, Long> {

    Optional<UserProgress> findByUserAndTopic(User user, Topic topic);

    List<UserProgress> findByUser(User user);

    long countByUserAndCompletedTrueAndTopicSectionCourse(
            User user,
            Course course
    );

    List<UserProgress> findByUserAndCompletedTrueAndTopicSectionCourse(User user, Course course);
}