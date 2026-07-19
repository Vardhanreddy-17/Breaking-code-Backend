package com.breakingcode.backend.service.impl;

import com.breakingcode.backend.dto.request.CreateSectionRequest;
import com.breakingcode.backend.dto.request.UpdateSectionRequest;
import com.breakingcode.backend.dto.response.SectionResponse;
import com.breakingcode.backend.entity.Course;
import com.breakingcode.backend.entity.Section;
import com.breakingcode.backend.exception.ResourceNotFoundException;
import com.breakingcode.backend.mapper.SectionMapper;
import com.breakingcode.backend.repository.CourseRepository;
import com.breakingcode.backend.repository.SectionRepository;
import com.breakingcode.backend.service.SectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class SectionServiceImpl implements SectionService {

    private final SectionRepository sectionRepository;
    private final CourseRepository courseRepository;
    private final SectionMapper sectionMapper;

    @Override
    public SectionResponse createSection(Long courseId,
                                         CreateSectionRequest request) {

        Course course = getCourseEntity(courseId);

        Section section = sectionMapper.toEntity(request, course);

        Section savedSection = sectionRepository.save(section);

        return sectionMapper.toResponse(savedSection);
    }

    @Override
    public SectionResponse updateSection(Long sectionId,
                                         UpdateSectionRequest request) {

        Section section = getSectionEntity(sectionId);

        sectionMapper.updateEntity(request, section);

        return sectionMapper.toResponse(section);
    }

    @Override
    public void deleteSection(Long sectionId) {

        Section section = getSectionEntity(sectionId);

        sectionRepository.delete(section);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SectionResponse> getSectionsByCourse(Long courseId) {

        Course course = getCourseEntity(courseId);

        return sectionRepository.findByCourseOrderByDisplayOrderAsc(course)
                .stream()
                .map(sectionMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public SectionResponse getSection(Long sectionId) {

        return sectionMapper.toResponse(getSectionEntity(sectionId));
    }

    private Course getCourseEntity(Long courseId) {

        return courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Course not found with id : " + courseId));
    }

    private Section getSectionEntity(Long sectionId) {

        return sectionRepository.findById(sectionId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Section not found with id : " + sectionId));
    }
}