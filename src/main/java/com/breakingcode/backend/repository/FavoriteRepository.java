package com.breakingcode.backend.repository;

import com.breakingcode.backend.entity.Favorite;
import com.breakingcode.backend.entity.Topic;
import com.breakingcode.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FavoriteRepository extends JpaRepository<Favorite, Long> {

    Optional<Favorite> findByUserAndTopic(User user, Topic topic);
}