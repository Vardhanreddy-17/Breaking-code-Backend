package com.breakingcode.backend.dto.response;


import com.breakingcode.backend.enums.CourseType;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseResponse {

    private Long id;

    private String title;

    private String description;

    private CourseType courseType;

    private Boolean published;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}