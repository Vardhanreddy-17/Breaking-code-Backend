package com.breakingcode.backend.dto.request;

import com.breakingcode.backend.enums.CourseType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateCourseRequest {

    @NotBlank
    private String title;

    @NotBlank
    private String description;

    @NotNull
    private CourseType courseType;
}