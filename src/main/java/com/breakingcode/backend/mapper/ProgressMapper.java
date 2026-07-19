package com.breakingcode.backend.mapper;

import com.breakingcode.backend.dto.response.ProgressResponse;
import com.breakingcode.backend.entity.UserProgress;
import org.springframework.stereotype.Component;

@Component
public class ProgressMapper {

    public ProgressResponse toResponse(UserProgress progress) {

        return ProgressResponse.builder()
                .topicId(progress.getTopic().getId())
                .completed(progress.getCompleted())
                .completedAt(progress.getCompletedAt())
                .build();
    }
}