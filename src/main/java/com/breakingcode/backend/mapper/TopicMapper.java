package com.breakingcode.backend.mapper;

import com.breakingcode.backend.dto.request.CreateTopicRequest;
import com.breakingcode.backend.dto.request.UpdateTopicRequest;
import com.breakingcode.backend.dto.response.TopicDetailsResponse;
import com.breakingcode.backend.dto.response.TopicResponse;
import com.breakingcode.backend.entity.Section;
import com.breakingcode.backend.entity.Topic;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class TopicMapper {

    public Topic toEntity(CreateTopicRequest request, Section section) {

        return Topic.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .youtubeUrl(request.getYoutubeUrl())
                .practiceUrl(request.getPracticeUrl())
                .difficulty(request.getDifficulty())
                .displayOrder(request.getDisplayOrder())
                .published(false)
                .section(section)
                .build();
    }

    public TopicResponse toResponse(Topic topic) {

        return TopicResponse.builder()
                .id(topic.getId())
                .title(topic.getTitle())
                .description(topic.getDescription())
                .youtubeUrl(topic.getYoutubeUrl())
                .practiceUrl(topic.getPracticeUrl())
                .difficulty(topic.getDifficulty())
                .published(topic.getPublished())
                .displayOrder(topic.getDisplayOrder())
                .sectionId(topic.getSection().getId())
                .createdAt(topic.getCreatedAt())
                .updatedAt(topic.getUpdatedAt())
                .build();
    }

    public void updateEntity(UpdateTopicRequest request, Topic topic) {

        topic.setTitle(request.getTitle());
        topic.setDescription(request.getDescription());
        topic.setYoutubeUrl(request.getYoutubeUrl());
        topic.setPracticeUrl(request.getPracticeUrl());
        topic.setDifficulty(request.getDifficulty());
        topic.setDisplayOrder(request.getDisplayOrder());
    }


    public List<TopicDetailsResponse> toDetailsResponseList(List<Topic> topics) {

        return topics.stream()
                .map(this::toDetailsResponse)
                .toList();
    }

    public TopicDetailsResponse toDetailsResponse(Topic topic) {

        return TopicDetailsResponse.builder()
                .id(topic.getId())
                .title(topic.getTitle())
                .description(topic.getDescription())
                .youtubeUrl(topic.getYoutubeUrl())
                .practiceUrl(topic.getPracticeUrl())
                .difficulty(topic.getDifficulty())
                .displayOrder(topic.getDisplayOrder())
                .build();
    }
}