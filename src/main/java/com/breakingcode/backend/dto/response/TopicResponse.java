package com.breakingcode.backend.dto.response;

import com.breakingcode.backend.enums.Difficulty;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TopicResponse {

    private Long id;

    private String title;

    private String description;

    private String youtubeUrl;

    private String practiceUrl;

    private Difficulty difficulty;

    private Boolean published;

    private Integer displayOrder;

    private Long sectionId;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
