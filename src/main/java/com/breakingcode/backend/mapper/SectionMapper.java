package com.breakingcode.backend.mapper;

import com.breakingcode.backend.dto.request.CreateSectionRequest;
import com.breakingcode.backend.dto.request.UpdateSectionRequest;
import com.breakingcode.backend.dto.response.SectionResponse;
import com.breakingcode.backend.entity.Course;
import com.breakingcode.backend.entity.Section;
import org.springframework.stereotype.Component;

@Component
public class SectionMapper {

    public Section toEntity(CreateSectionRequest request, Course course) {

        return Section.builder()
                .title(request.getTitle())
                .displayOrder(request.getDisplayOrder())
                .course(course)
                .build();
    }

    public SectionResponse toResponse(Section section) {

        return SectionResponse.builder()
                .id(section.getId())
                .title(section.getTitle())
                .displayOrder(section.getDisplayOrder())
                .courseId(section.getCourse().getId())
                .createdAt(section.getCreatedAt())
                .updatedAt(section.getUpdatedAt())
                .build();
    }

    public void updateEntity(UpdateSectionRequest request, Section section) {

        section.setTitle(request.getTitle());
        section.setDisplayOrder(request.getDisplayOrder());
    }
}