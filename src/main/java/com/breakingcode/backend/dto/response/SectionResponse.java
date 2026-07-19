package com.breakingcode.backend.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SectionResponse {

    private Long id;

    private String title;

    private Integer displayOrder;

    private Long courseId;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}