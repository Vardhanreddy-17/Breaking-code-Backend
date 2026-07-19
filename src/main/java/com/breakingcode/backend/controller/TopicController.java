package com.breakingcode.backend.controller;

import com.breakingcode.backend.dto.request.CreateTopicRequest;
import com.breakingcode.backend.dto.request.UpdateTopicRequest;
import com.breakingcode.backend.dto.response.ApiResponse;
import com.breakingcode.backend.dto.response.TopicResponse;
import com.breakingcode.backend.service.TopicService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class TopicController {

    private final TopicService topicService;

    @PostMapping("/admin/sections/{sectionId}/topics")
    public ResponseEntity<ApiResponse<TopicResponse>> createTopic(
            @PathVariable Long sectionId,
            @Valid @RequestBody CreateTopicRequest request) {

        TopicResponse response = topicService.createTopic(sectionId, request);

        return ResponseEntity.ok(
                ApiResponse.<TopicResponse>builder()
                        .success(true)
                        .message("Topic created successfully")
                        .data(response)
                        .build()
        );
    }

    @PutMapping("/admin/topics/{topicId}")
    public ResponseEntity<ApiResponse<TopicResponse>> updateTopic(
            @PathVariable Long topicId,
            @Valid @RequestBody UpdateTopicRequest request) {

        TopicResponse response = topicService.updateTopic(topicId, request);

        return ResponseEntity.ok(
                ApiResponse.<TopicResponse>builder()
                        .success(true)
                        .message("Topic updated successfully")
                        .data(response)
                        .build()
        );
    }

    @DeleteMapping("/admin/topics/{topicId}")
    public ResponseEntity<ApiResponse<Void>> deleteTopic(
            @PathVariable Long topicId) {

        topicService.deleteTopic(topicId);

        return ResponseEntity.ok(
                ApiResponse.<Void>builder()
                        .success(true)
                        .message("Topic deleted successfully")
                        .build()
        );
    }

    @PatchMapping("/admin/topics/{topicId}/publish")
    public ResponseEntity<ApiResponse<TopicResponse>> publishTopic(
            @PathVariable Long topicId) {

        TopicResponse response = topicService.publishTopic(topicId);

        return ResponseEntity.ok(
                ApiResponse.<TopicResponse>builder()
                        .success(true)
                        .message("Topic published successfully")
                        .data(response)
                        .build()
        );
    }

    @PatchMapping("/admin/topics/{topicId}/unpublish")
    public ResponseEntity<ApiResponse<TopicResponse>> unpublishTopic(
            @PathVariable Long topicId) {

        TopicResponse response = topicService.unpublishTopic(topicId);

        return ResponseEntity.ok(
                ApiResponse.<TopicResponse>builder()
                        .success(true)
                        .message("Topic unpublished successfully")
                        .data(response)
                        .build()
        );
    }

    @GetMapping("/sections/{sectionId}/topics")
    public ResponseEntity<ApiResponse<List<TopicResponse>>> getTopicsBySection(
            @PathVariable Long sectionId) {

        List<TopicResponse> response =
                topicService.getTopicsBySection(sectionId);

        return ResponseEntity.ok(
                ApiResponse.<List<TopicResponse>>builder()
                        .success(true)
                        .message("Topics fetched successfully")
                        .data(response)
                        .build()
        );
    }

    @GetMapping("/topics/{topicId}")
    public ResponseEntity<ApiResponse<TopicResponse>> getTopic(
            @PathVariable Long topicId) {

        TopicResponse response =
                topicService.getTopic(topicId);

        return ResponseEntity.ok(
                ApiResponse.<TopicResponse>builder()
                        .success(true)
                        .message("Topic fetched successfully")
                        .data(response)
                        .build()
        );
    }
}