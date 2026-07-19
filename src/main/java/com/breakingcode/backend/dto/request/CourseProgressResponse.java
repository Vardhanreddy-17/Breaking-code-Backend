package com.breakingcode.backend.dto.request;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseProgressResponse {

    private Long courseId;

    private Integer totalTopics;

    private Integer completedTopics;

    private Double progressPercentage;
}
