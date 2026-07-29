package com.breakingcode.backend.service.impl;

import com.breakingcode.backend.dto.response.FavoriteCourseResponse;
import com.breakingcode.backend.entity.Course;
import com.breakingcode.backend.entity.Favorite;
import com.breakingcode.backend.entity.User;
import com.breakingcode.backend.exception.BadRequestException;
import com.breakingcode.backend.exception.ResourceNotFoundException;
import com.breakingcode.backend.mapper.FavoriteMapper;
import com.breakingcode.backend.repository.CourseRepository;
import com.breakingcode.backend.repository.FavoriteRepository;
import com.breakingcode.backend.repository.UserRepository;
import com.breakingcode.backend.service.FavoriteService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class FavoriteServiceImpl implements FavoriteService {

    private final FavoriteRepository favoriteRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;
    private final FavoriteMapper favoriteMapper;

    @Override
    public void addFavorite(Long courseId, UserDetails userDetails) {

        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course not found"));

        if (favoriteRepository.existsByUserAndCourse(user, course)) {
            throw new BadRequestException("Course is already in favorites");
        }

        Favorite favorite = Favorite.builder()
                .user(user)
                .course(course)
                .build();

        favoriteRepository.save(favorite);
    }

    @Override
    public void removeFavorite(Long courseId, UserDetails userDetails) {

        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course not found"));

        Favorite favorite = favoriteRepository.findByUserAndCourse(user, course)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Favorite not found"));

        favoriteRepository.delete(favorite);
    }

    @Override
    public List<FavoriteCourseResponse> getFavorites(UserDetails userDetails) {

        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        List<Favorite> favorites = favoriteRepository.findByUser(user);

        List<Course> courses = favorites.stream()
                .map(Favorite::getCourse)
                .toList();

        return favoriteMapper.toResponseList(courses);
    }
}