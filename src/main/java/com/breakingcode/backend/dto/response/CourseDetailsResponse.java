package com.breakingcode.backend.dto.response;

import com.breakingcode.backend.enums.CourseType;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseDetailsResponse {

    private Long id;

    private String title;

    private String description;

    private CourseType courseType;

    private Boolean published;

    private List<SectionDetailsResponse> sections;
}