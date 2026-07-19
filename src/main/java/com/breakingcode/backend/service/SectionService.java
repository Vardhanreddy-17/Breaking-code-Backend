package com.breakingcode.backend.service;

import com.breakingcode.backend.dto.request.CreateSectionRequest;
import com.breakingcode.backend.dto.request.UpdateSectionRequest;
import com.breakingcode.backend.dto.response.SectionResponse;

import java.util.List;

public interface SectionService {

    SectionResponse createSection(Long courseId,
                                  CreateSectionRequest request);

    SectionResponse updateSection(Long sectionId,
                                  UpdateSectionRequest request);

    void deleteSection(Long sectionId);

    List<SectionResponse> getSectionsByCourse(Long courseId);

    SectionResponse getSection(Long sectionId);
}