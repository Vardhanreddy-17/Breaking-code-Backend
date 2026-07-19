package com.breakingcode.backend.dto.response;

import com.breakingcode.backend.enums.Difficulty;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TopicDetailsResponse {

    private Long id;

    private String title;

    private String description;

    private String youtubeUrl;

    private String practiceUrl;

    private Difficulty difficulty;

    private Integer displayOrder;
}