package com.breakingcode.backend.service.impl;

import com.breakingcode.backend.dto.request.CreateTopicRequest;
import com.breakingcode.backend.dto.request.UpdateTopicRequest;
import com.breakingcode.backend.dto.response.TopicResponse;
import com.breakingcode.backend.entity.Section;
import com.breakingcode.backend.entity.Topic;
import com.breakingcode.backend.exception.ResourceNotFoundException;
import com.breakingcode.backend.mapper.TopicMapper;
import com.breakingcode.backend.repository.SectionRepository;
import com.breakingcode.backend.repository.TopicRepository;
import com.breakingcode.backend.service.TopicService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TopicServiceImpl implements TopicService {

    private final TopicRepository topicRepository;
    private final SectionRepository sectionRepository;
    private final TopicMapper topicMapper;

    @Override
    public TopicResponse createTopic(Long sectionId, CreateTopicRequest request) {

        Section section = getSectionEntity(sectionId);

        Topic topic = topicMapper.toEntity(request, section);

        Topic savedTopic = topicRepository.save(topic);

        return topicMapper.toResponse(savedTopic);
    }

    @Override
    public TopicResponse updateTopic(Long topicId, UpdateTopicRequest request) {

        Topic topic = getTopicEntity(topicId);

        topicMapper.updateEntity(request, topic);

        return topicMapper.toResponse(topic);
    }

    @Override
    public void deleteTopic(Long topicId) {

        Topic topic = getTopicEntity(topicId);

        topicRepository.delete(topic);
    }

    @Override
    @Transactional(readOnly = true)
    public TopicResponse getTopic(Long topicId) {

        return topicMapper.toResponse(getTopicEntity(topicId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<TopicResponse> getTopicsBySection(Long sectionId) {

        Section section = getSectionEntity(sectionId);

        return topicRepository.findBySectionOrderByDisplayOrderAsc(section)
                .stream()
                .map(topicMapper::toResponse)
                .toList();
    }

    @Override
    public TopicResponse publishTopic(Long topicId) {

        Topic topic = getTopicEntity(topicId);

        topic.setPublished(true);

        return topicMapper.toResponse(topic);
    }

    @Override
    public TopicResponse unpublishTopic(Long topicId) {

        Topic topic = getTopicEntity(topicId);

        topic.setPublished(false);

        return topicMapper.toResponse(topic);
    }

    private Section getSectionEntity(Long sectionId) {

        return sectionRepository.findById(sectionId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Section not found with id : " + sectionId));
    }

    private Topic getTopicEntity(Long topicId) {

        return topicRepository.findById(topicId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Topic not found with id : " + topicId));
    }
}