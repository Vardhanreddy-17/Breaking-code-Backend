package com.breakingcode.backend.dto.response;

import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SectionDetailsResponse {

    private Long id;

    private String title;

    private Integer displayOrder;

    private List<TopicDetailsResponse> topics;
}