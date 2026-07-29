package com.breakingcode.backend.service;

import com.breakingcode.backend.dto.request.CreateCourseRequest;
import com.breakingcode.backend.dto.request.UpdateCourseRequest;
import com.breakingcode.backend.dto.response.CourseDetailsResponse;
import com.breakingcode.backend.dto.response.CourseResponse;
import com.breakingcode.backend.dto.response.PageResponse;

import java.util.List;

public interface CourseService {

    CourseResponse createCourse(CreateCourseRequest request);

    CourseResponse updateCourse(Long id, UpdateCourseRequest request);

    void deleteCourse(Long id);

    CourseResponse getCourse(Long id);

    List<CourseResponse> getAllCourses();

    CourseResponse publishCourse(Long id);

    CourseResponse unpublishCourse(Long id);

    CourseDetailsResponse getCourseDetails(Long courseId);

    PageResponse<CourseResponse> getCourses(
            int page,
            int size,
            String keyword
    );
}