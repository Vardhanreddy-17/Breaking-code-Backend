package com.breakingcode.backend.mapper;

import com.breakingcode.backend.dto.request.CreateCourseRequest;
import com.breakingcode.backend.dto.request.UpdateCourseRequest;
import com.breakingcode.backend.dto.response.CourseDetailsResponse;
import com.breakingcode.backend.dto.response.CourseResponse;
import com.breakingcode.backend.dto.response.SectionDetailsResponse;
import com.breakingcode.backend.dto.response.TopicDetailsResponse;
import com.breakingcode.backend.entity.Course;
import com.breakingcode.backend.entity.Section;
import com.breakingcode.backend.entity.Topic;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;

@Component
public class CourseMapper {

    public Course toEntity(CreateCourseRequest request) {

        return Course.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .courseType(request.getCourseType())
                .published(false)
                .build();
    }

    public CourseResponse toResponse(Course course) {

        return CourseResponse.builder()
                .id(course.getId())
                .title(course.getTitle())
                .description(course.getDescription())
                .courseType(course.getCourseType())
                .published(course.getPublished())
                .createdAt(course.getCreatedAt())
                .updatedAt(course.getUpdatedAt())
                .build();
    }

    public void updateEntity(UpdateCourseRequest request, Course course) {

        course.setTitle(request.getTitle());
        course.setDescription(request.getDescription());
        course.setCourseType(request.getCourseType());
    }

    public CourseDetailsResponse toDetailsResponse(Course course) {

        return CourseDetailsResponse.builder()
                .id(course.getId())
                .title(course.getTitle())
                .description(course.getDescription())
                .courseType(course.getCourseType())
                .published(course.getPublished())
                .sections(mapSections(course.getSections()))
                .build();
    }

    private List<SectionDetailsResponse> mapSections(List<Section> sections) {

        return sections.stream()
                .sorted(Comparator.comparing(Section::getDisplayOrder))
                .map(this::mapSection)
                .toList();
    }

    private SectionDetailsResponse mapSection(Section section) {

        return SectionDetailsResponse.builder()
                .id(section.getId())
                .title(section.getTitle())
                .displayOrder(section.getDisplayOrder())
                .topics(mapTopics(section.getTopics()))
                .build();
    }

    private List<TopicDetailsResponse> mapTopics(List<Topic> topics) {

        return topics.stream()
                .sorted(Comparator.comparing(Topic::getDisplayOrder))
                .map(this::mapTopic)
                .toList();
    }

    private TopicDetailsResponse mapTopic(Topic topic) {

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