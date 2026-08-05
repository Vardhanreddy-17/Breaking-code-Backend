package com.breakingcode.backend.service;

import com.breakingcode.backend.dto.response.CourseProgressResponse;
import com.breakingcode.backend.dto.response.ProgressResponse;

public interface ProgressService {
    ProgressResponse markTopicCompleted(Long topicId);
    ProgressResponse markTopicIncomplete(Long topicId);
    CourseProgressResponse getCourseProgress(Long courseId);
}