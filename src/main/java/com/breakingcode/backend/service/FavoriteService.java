package com.breakingcode.backend.service;

import com.breakingcode.backend.dto.response.FavoriteCourseResponse;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;

public interface FavoriteService {

    void addFavorite(Long courseId, UserDetails userDetails);

    void removeFavorite(Long courseId, UserDetails userDetails);

    List<FavoriteCourseResponse> getFavorites(UserDetails userDetails);
}