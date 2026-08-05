package com.breakingcode.backend.service.impl;

import com.breakingcode.backend.dto.response.CourseProgressResponse;
import com.breakingcode.backend.dto.response.ProgressResponse;
import com.breakingcode.backend.entity.Course;
import com.breakingcode.backend.entity.Topic;
import com.breakingcode.backend.entity.User;
import com.breakingcode.backend.entity.UserProgress;
import com.breakingcode.backend.exception.ResourceNotFoundException;
import com.breakingcode.backend.mapper.ProgressMapper;
import com.breakingcode.backend.repository.CourseRepository;
import com.breakingcode.backend.repository.TopicRepository;
import com.breakingcode.backend.repository.UserProgressRepository;
import com.breakingcode.backend.repository.UserRepository;
import com.breakingcode.backend.service.ProgressService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProgressServiceImpl implements ProgressService {

    private final UserProgressRepository progressRepository;
    private final UserRepository userRepository;
    private final TopicRepository topicRepository;
    private final ProgressMapper progressMapper;
    private final CourseRepository courseRepository;

    @Override
    public ProgressResponse markTopicCompleted(Long topicId) {

        User user = getCurrentUser();

        Topic topic = getTopic(topicId);

        UserProgress progress = progressRepository
                .findByUserAndTopic(user, topic)
                .orElseGet(() -> UserProgress.builder()
                        .user(user)
                        .topic(topic)
                        .build());

        progress.setCompleted(true);
        progress.setCompletedAt(LocalDateTime.now());

        UserProgress saved = progressRepository.save(progress);

        return progressMapper.toResponse(saved);
    }

    @Override
    public ProgressResponse markTopicIncomplete(Long topicId) {

        User user = getCurrentUser();

        Topic topic = getTopic(topicId);

        UserProgress progress = progressRepository.findByUserAndTopic(user, topic)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Progress not found"));

        progress.setCompleted(false);
        progress.setCompletedAt(null);

        UserProgress saved = progressRepository.save(progress);

        return progressMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public CourseProgressResponse getCourseProgress(Long courseId) {

        User user = getCurrentUser();

        Course course = getCourse(courseId);

        long totalTopics =
                topicRepository.countBySectionCourse(course);

        long completedTopics =
                progressRepository.countByUserAndCompletedTrueAndTopicSectionCourse(user, course);

        double percentage = totalTopics == 0
                ? 0.0
                : ((double) completedTopics / totalTopics) * 100;

        if (totalTopics > 0) {
            percentage = Math.round(percentage * 100.0) / 100.0;
        }

        List<Long> completedTopicIds =
                progressRepository
                        .findByUserAndCompletedTrueAndTopicSectionCourse(user, course)
                        .stream()
                        .map(progress -> progress.getTopic().getId())
                        .toList();

        return CourseProgressResponse.builder()
                .courseId(courseId)
                .totalTopics((int) totalTopics)
                .completedTopics((int) completedTopics)
                .progressPercentage(percentage)
                .completedTopicIds(completedTopicIds)
                .build();
    }

    private Course getCourse(Long courseId) {

        return courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Course not found with id : " + courseId));
    }

    private User getCurrentUser() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

    }

    private Topic getTopic(Long topicId) {

        return topicRepository.findById(topicId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Topic not found with id : " + topicId));

    }


}