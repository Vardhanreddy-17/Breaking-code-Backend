package com.breakingcode.backend.controller;


import com.breakingcode.backend.dto.response.ApiResponse;
import com.breakingcode.backend.dto.response.FavoriteCourseResponse;
import com.breakingcode.backend.service.FavoriteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user/favorites")
@RequiredArgsConstructor
public class FavoriteController {

    private final FavoriteService favoriteService;

    @PostMapping("/{courseId}")
    public ResponseEntity<ApiResponse<Void>> addFavorite(
            @PathVariable Long courseId,
            @AuthenticationPrincipal UserDetails userDetails) {

        favoriteService.addFavorite(courseId, userDetails);

        return ResponseEntity.ok(
                ApiResponse.success(
                        null,
                        "Course added to favorites successfully"
                )
        );
    }

    @DeleteMapping("/{courseId}")
    public ResponseEntity<ApiResponse<Void>> removeFavorite(
            @PathVariable Long courseId,
            @AuthenticationPrincipal UserDetails userDetails) {

        favoriteService.removeFavorite(courseId, userDetails);

        return ResponseEntity.ok(
                ApiResponse.success(
                        null,
                        "Course removed from favorites successfully"
                )
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<FavoriteCourseResponse>>> getFavorites(
            @AuthenticationPrincipal UserDetails userDetails) {

        List<FavoriteCourseResponse> favorites =
                favoriteService.getFavorites(userDetails);

        return ResponseEntity.ok(
                ApiResponse.success(
                        favorites,
                        "Favorites fetched successfully"
                )
        );
    }
}
