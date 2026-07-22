package com.sahayai.controller;

import com.sahayai.entity.Scheme;
import com.sahayai.security.JwtService;
import com.sahayai.service.FavoriteService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/favorites")
@RequiredArgsConstructor
public class FavoriteController {

    private final FavoriteService favoriteService;
    private final JwtService jwtService;

    @PostMapping("/{schemeId}")
    public String addFavorite(@PathVariable Long schemeId,
                              HttpServletRequest request) {

        String authHeader = request.getHeader("Authorization");
        String token = authHeader.substring(7);
        String email = jwtService.extractUsername(token);

        favoriteService.addFavorite(schemeId, email);

        return "Scheme added to favorites successfully.";
    }

    @GetMapping
    public List<Scheme> getFavorites(HttpServletRequest request) {

        String authHeader = request.getHeader("Authorization");
        String token = authHeader.substring(7);
        String email = jwtService.extractUsername(token);

        return favoriteService.getFavoriteSchemes(email);
    }

    @DeleteMapping("/{schemeId}")
    public String removeFavorite(@PathVariable Long schemeId,
                                 HttpServletRequest request) {

        String authHeader = request.getHeader("Authorization");
        String token = authHeader.substring(7);
        String email = jwtService.extractUsername(token);

        favoriteService.removeFavorite(schemeId, email);

        return "Scheme removed from favorites successfully.";
    }
}