package com.breakingcode.backend.repository;

import com.breakingcode.backend.entity.Course;
import com.breakingcode.backend.entity.Favorite;
import com.breakingcode.backend.entity.Topic;
import com.breakingcode.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FavoriteRepository extends JpaRepository<Favorite, Long> {

    boolean existsByUserAndCourse(User user, Course course);

    Optional<Favorite> findByUserAndCourse(User user, Course course);

    List<Favorite> findByUser(User user);
}