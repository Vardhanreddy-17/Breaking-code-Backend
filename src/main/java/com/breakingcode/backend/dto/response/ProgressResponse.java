package com.breakingcode.backend.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProgressResponse {

    private Long topicId;

    private Boolean completed;

    private LocalDateTime completedAt;
}
