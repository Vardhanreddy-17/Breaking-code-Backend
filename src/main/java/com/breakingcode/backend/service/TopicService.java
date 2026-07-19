package com.breakingcode.backend.service;

import com.breakingcode.backend.dto.request.CreateTopicRequest;
import com.breakingcode.backend.dto.request.UpdateTopicRequest;
import com.breakingcode.backend.dto.response.TopicResponse;

import java.util.List;

public interface TopicService {

    TopicResponse createTopic(Long sectionId,
                              CreateTopicRequest request);

    TopicResponse updateTopic(Long topicId,
                              UpdateTopicRequest request);

    void deleteTopic(Long topicId);

    TopicResponse getTopic(Long topicId);

    List<TopicResponse> getTopicsBySection(Long sectionId);

    TopicResponse publishTopic(Long topicId);

    TopicResponse unpublishTopic(Long topicId);
}