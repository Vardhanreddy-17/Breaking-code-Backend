package com.breakingcode.backend.controller;

import com.breakingcode.backend.dto.request.CreateSectionRequest;
import com.breakingcode.backend.dto.request.UpdateSectionRequest;
import com.breakingcode.backend.dto.response.ApiResponse;
import com.breakingcode.backend.dto.response.SectionResponse;
import com.breakingcode.backend.service.SectionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class SectionController {

    private final SectionService sectionService;

    @PostMapping("/admin/courses/{courseId}/sections")
    public ResponseEntity<ApiResponse<SectionResponse>> createSection(
            @PathVariable Long courseId,
            @Valid @RequestBody CreateSectionRequest request) {

        SectionResponse response = sectionService.createSection(courseId, request);

        return ResponseEntity.ok(
                ApiResponse.<SectionResponse>builder()
                        .success(true)
                        .message("Section created successfully")
                        .data(response)
                        .build()
        );
    }

    @PutMapping("/admin/sections/{sectionId}")
    public ResponseEntity<ApiResponse<SectionResponse>> updateSection(
            @PathVariable Long sectionId,
            @Valid @RequestBody UpdateSectionRequest request) {

        SectionResponse response = sectionService.updateSection(sectionId, request);

        return ResponseEntity.ok(
                ApiResponse.<SectionResponse>builder()
                        .success(true)
                        .message("Section updated successfully")
                        .data(response)
                        .build()
        );
    }

    @DeleteMapping("/admin/sections/{sectionId}")
    public ResponseEntity<ApiResponse<Void>> deleteSection(
            @PathVariable Long sectionId) {

        sectionService.deleteSection(sectionId);

        return ResponseEntity.ok(
                ApiResponse.<Void>builder()
                        .success(true)
                        .message("Section deleted successfully")
                        .build()
        );
    }

    @GetMapping("/courses/{courseId}/sections")
    public ResponseEntity<ApiResponse<List<SectionResponse>>> getSectionsByCourse(
            @PathVariable Long courseId) {

        List<SectionResponse> response =
                sectionService.getSectionsByCourse(courseId);

        return ResponseEntity.ok(
                ApiResponse.<List<SectionResponse>>builder()
                        .success(true)
                        .message("Sections fetched successfully")
                        .data(response)
                        .build()
        );
    }

    @GetMapping("/sections/{sectionId}")
    public ResponseEntity<ApiResponse<SectionResponse>> getSection(
            @PathVariable Long sectionId) {

        SectionResponse response =
                sectionService.getSection(sectionId);

        return ResponseEntity.ok(
                ApiResponse.<SectionResponse>builder()
                        .success(true)
                        .message("Section fetched successfully")
                        .data(response)
                        .build()
        );
    }
}