package com.breakingcode.backend.controller;

import com.breakingcode.backend.dto.response.CourseProgressResponse;
import com.breakingcode.backend.dto.response.ApiResponse;
import com.breakingcode.backend.dto.response.ProgressResponse;
import com.breakingcode.backend.service.ProgressService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class ProgressController {

    private final ProgressService progressService;

    @PostMapping("/topics/{topicId}/complete")
    public ResponseEntity<ApiResponse<ProgressResponse>> completeTopic(
            @PathVariable Long topicId) {

        ProgressResponse response =
                progressService.markTopicCompleted(topicId);

        return ResponseEntity.ok(
                ApiResponse.<ProgressResponse>builder()
                        .success(true)
                        .message("Topic marked as completed")
                        .data(response)
                        .build()
        );
    }

    @DeleteMapping("/topics/{topicId}/complete")
    public ResponseEntity<ApiResponse<ProgressResponse>> markTopicIncomplete(
            @PathVariable Long topicId) {

        ProgressResponse response = progressService.markTopicIncomplete(topicId);

        return ResponseEntity.ok(
                ApiResponse.<ProgressResponse>builder()
                        .success(true)
                        .message("Topic marked as incomplete")
                        .data(response)
                        .build()
        );
    }

    @GetMapping("/courses/{courseId}/progress")
    public ResponseEntity<ApiResponse<CourseProgressResponse>> getCourseProgress(
            @PathVariable Long courseId) {

        CourseProgressResponse response =
                progressService.getCourseProgress(courseId);

        return ResponseEntity.ok(
                ApiResponse.<CourseProgressResponse>builder()
                        .success(true)
                        .message("Course progress fetched successfully")
                        .data(response)
                        .build()
        );
    }

}