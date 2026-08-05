package com.breakingcode.backend.dto.response;

import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseProgressResponse {

    private Long courseId;

    private Integer totalTopics;

    private Integer completedTopics;

    private double progressPercentage;

    private List<Long> completedTopicIds;

}