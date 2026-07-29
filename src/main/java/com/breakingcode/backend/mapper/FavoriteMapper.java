package com.breakingcode.backend.mapper;

import com.breakingcode.backend.dto.response.FavoriteCourseResponse;
import com.breakingcode.backend.entity.Course;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FavoriteMapper {

    public FavoriteCourseResponse toResponse(Course course) {
        return FavoriteCourseResponse.builder()
                .id(course.getId())
                .title(course.getTitle())
                .description(course.getDescription())
                .courseType(course.getCourseType())
                .build();
    }

    public List<FavoriteCourseResponse> toResponseList(List<Course> courses) {
        return courses.stream()
                .map(this::toResponse)
                .toList();
    }
}
