package com.breakingcode.backend.mapper;

import com.breakingcode.backend.dto.request.CreateCourseRequest;
import com.breakingcode.backend.dto.request.UpdateCourseRequest;
import com.breakingcode.backend.dto.response.CourseResponse;
import com.breakingcode.backend.entity.Course;
import org.springframework.stereotype.Component;

@Component
public class CourseMapper {

    public Course toEntity(CreateCourseRequest request) {

        return Course.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .courseType(request.getCourseType())
                .published(false)
                .build();
    }

    public CourseResponse toResponse(Course course) {

        return CourseResponse.builder()
                .id(course.getId())
                .title(course.getTitle())
                .description(course.getDescription())
                .courseType(course.getCourseType())
                .published(course.getPublished())
                .createdAt(course.getCreatedAt())
                .updatedAt(course.getUpdatedAt())
                .build();
    }

    public void updateEntity(UpdateCourseRequest request, Course course) {

        course.setTitle(request.getTitle());
        course.setDescription(request.getDescription());
        course.setCourseType(request.getCourseType());
    }
}