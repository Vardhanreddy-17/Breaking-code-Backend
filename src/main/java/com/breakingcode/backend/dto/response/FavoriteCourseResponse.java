package com.breakingcode.backend.dto.response;

import com.breakingcode.backend.enums.CourseType;
import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FavoriteCourseResponse {

    private Long id;

    private String title;

    private String description;

    private CourseType courseType;

    private boolean published;
}
