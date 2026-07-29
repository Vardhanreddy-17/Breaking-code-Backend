package com.breakingcode.backend.controller;

import com.breakingcode.backend.dto.request.CreateCourseRequest;
import com.breakingcode.backend.dto.request.UpdateCourseRequest;
import com.breakingcode.backend.dto.response.ApiResponse;
import com.breakingcode.backend.dto.response.CourseDetailsResponse;
import com.breakingcode.backend.dto.response.CourseResponse;
import com.breakingcode.backend.dto.response.PageResponse;
import com.breakingcode.backend.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @PostMapping("/admin/courses")
    public ResponseEntity<ApiResponse<CourseResponse>> createCourse(
            @Valid @RequestBody CreateCourseRequest request) {

        CourseResponse response = courseService.createCourse(request);

        return ResponseEntity.ok(
                ApiResponse.<CourseResponse>builder()
                        .success(true)
                        .message("Course created successfully")
                        .data(response)
                        .build()
        );
    }

    @PutMapping("/admin/courses/{id}")
    public ResponseEntity<ApiResponse<CourseResponse>> updateCourse(
            @PathVariable Long id,
            @Valid @RequestBody UpdateCourseRequest request) {

        CourseResponse response = courseService.updateCourse(id, request);

        return ResponseEntity.ok(
                ApiResponse.<CourseResponse>builder()
                        .success(true)
                        .message("Course updated successfully")
                        .data(response)
                        .build()
        );
    }

    @DeleteMapping("/admin/courses/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteCourse(
            @PathVariable Long id) {

        courseService.deleteCourse(id);

        return ResponseEntity.ok(
                ApiResponse.<Void>builder()
                        .success(true)
                        .message("Course deleted successfully")
                        .build()
        );
    }

    @PatchMapping("/admin/courses/{id}/publish")
    public ResponseEntity<ApiResponse<CourseResponse>> publishCourse(
            @PathVariable Long id) {

        CourseResponse response = courseService.publishCourse(id);

        return ResponseEntity.ok(
                ApiResponse.<CourseResponse>builder()
                        .success(true)
                        .message("Course published successfully")
                        .data(response)
                        .build()
        );
    }

    @PatchMapping("/admin/courses/{id}/unpublish")
    public ResponseEntity<ApiResponse<CourseResponse>> unpublishCourse(
            @PathVariable Long id) {

        CourseResponse response = courseService.unpublishCourse(id);

        return ResponseEntity.ok(
                ApiResponse.<CourseResponse>builder()
                        .success(true)
                        .message("Course unpublished successfully")
                        .data(response)
                        .build()
        );
    }

    @GetMapping("/courses")
    public ResponseEntity<ApiResponse<PageResponse<CourseResponse>>> getCourses(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "10") int size,

            @RequestParam(required = false) String keyword) {

        PageResponse<CourseResponse> response =
                courseService.getCourses(page, size, keyword);

        return ResponseEntity.ok(
                ApiResponse.success(
                        response,
                        "Courses fetched successfully"
                )
        );
    }

    @GetMapping("/courses/{id}")
    public ResponseEntity<ApiResponse<CourseResponse>> getCourse(
            @PathVariable Long id) {

        CourseResponse response = courseService.getCourse(id);

        return ResponseEntity.ok(
                ApiResponse.<CourseResponse>builder()
                        .success(true)
                        .message("Course fetched successfully")
                        .data(response)
                        .build()
        );
    }

    @GetMapping("/course/{courseId}")
    public ResponseEntity<ApiResponse<CourseDetailsResponse>> getCourseDetails(
            @PathVariable Long courseId) {

        CourseDetailsResponse response = courseService.getCourseDetails(courseId);

        return ResponseEntity.ok(
                ApiResponse.<CourseDetailsResponse>builder()
                        .success(true)
                        .message("Course fetched successfully")
                        .data(response)
                        .build()
        );
    }

}