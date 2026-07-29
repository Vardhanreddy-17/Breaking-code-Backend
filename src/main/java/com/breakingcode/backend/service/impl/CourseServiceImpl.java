package com.breakingcode.backend.service.impl;

import com.breakingcode.backend.dto.request.CreateCourseRequest;
import com.breakingcode.backend.dto.request.UpdateCourseRequest;
import com.breakingcode.backend.dto.response.CourseDetailsResponse;
import com.breakingcode.backend.dto.response.CourseResponse;
import com.breakingcode.backend.dto.response.PageResponse;
import com.breakingcode.backend.entity.Course;
import com.breakingcode.backend.exception.ResourceNotFoundException;
import com.breakingcode.backend.mapper.CourseMapper;
import com.breakingcode.backend.repository.CourseRepository;
import com.breakingcode.backend.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;

    @Override
    public CourseResponse createCourse(CreateCourseRequest request) {

        Course course = courseMapper.toEntity(request);

        Course savedCourse = courseRepository.save(course);

        return courseMapper.toResponse(savedCourse);
    }

    @Override
    public CourseResponse updateCourse(Long id, UpdateCourseRequest request) {

        Course course = getCourseEntity(id);

        courseMapper.updateEntity(request, course);

        return courseMapper.toResponse(course);
    }

    @Override
    public void deleteCourse(Long id) {

        Course course = getCourseEntity(id);

        courseRepository.delete(course);
    }

    @Override
    @Transactional(readOnly = true)
    public CourseResponse getCourse(Long id) {

        return courseMapper.toResponse(getCourseEntity(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseResponse> getAllCourses() {

        return courseRepository.findAll()
                .stream()
                .map(courseMapper::toResponse)
                .toList();
    }

    @Override
    public CourseResponse publishCourse(Long id) {

        Course course = getCourseEntity(id);

        course.setPublished(true);

        return courseMapper.toResponse(course);
    }

    @Override
    public CourseResponse unpublishCourse(Long id) {

        Course course = getCourseEntity(id);

        course.setPublished(false);

        return courseMapper.toResponse(course);
    }

    private Course getCourseEntity(Long id) {

        return courseRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course not found with id : " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public CourseDetailsResponse getCourseDetails(Long courseId) {

        Course course = getCourseEntity(courseId);

        return courseMapper.toDetailsResponse(course);
    }

    @Override
    public PageResponse<CourseResponse> getCourses(
            int page,
            int size,
            String keyword) {

        Pageable pageable = PageRequest.of(page, size);

        Page<Course> coursePage;

        if (keyword == null || keyword.isBlank()) {
            coursePage = courseRepository.findAll(pageable);
        } else {
            coursePage = courseRepository
                    .findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(keyword,keyword,pageable);
        }

        List<CourseResponse> courses = coursePage.getContent()
                .stream()
                .map(courseMapper::toResponse)
                .toList();

        return PageResponse.<CourseResponse>builder()
                .content(courses)
                .page(coursePage.getNumber())
                .size(coursePage.getSize())
                .totalElements(coursePage.getTotalElements())
                .totalPages(coursePage.getTotalPages())
                .last(coursePage.isLast())
                .build();
    }

}