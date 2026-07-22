package com.sahayai.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sahayai.dto.RecommendationResponse;
import com.sahayai.entity.Scheme;
import com.sahayai.security.JwtService;
import com.sahayai.service.SchemeService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/schemes")
@RequiredArgsConstructor
public class SchemeController {

    private final SchemeService schemeService;
    private final JwtService jwtService;

    @PostMapping
    public Scheme createScheme(@RequestBody Scheme scheme) {
        return schemeService.createScheme(scheme);
    }

    @GetMapping
    public List<Scheme> getAllSchemes() {
        return schemeService.getAllSchemes();
    }

    @GetMapping("/search")
    public List<Scheme> searchSchemes(@RequestParam String name) {
        return schemeService.searchSchemes(name);
    }

    @GetMapping("/filter")
    public List<Scheme> getSchemesByState(@RequestParam String state) {
        return schemeService.getSchemesByState(state);
    }

    @GetMapping("/{id}")
    public Scheme getSchemeById(@PathVariable Long id) {
        return schemeService.getSchemeById(id);
    }

    @PutMapping("/{id}")
    public Scheme updateScheme(@PathVariable Long id,
                               @RequestBody Scheme scheme) {
        return schemeService.updateScheme(id, scheme);
    }

    @DeleteMapping("/{id}")
    public String deleteScheme(@PathVariable Long id) {
        schemeService.deleteScheme(id);
        return "Scheme deleted successfully";
    }

    @GetMapping("/recommend")
    public List<Scheme> getRecommendedSchemes(HttpServletRequest request) {

        String authHeader = request.getHeader("Authorization");
        String token = authHeader.substring(7);

        String email = jwtService.extractUsername(token);

        return schemeService.getRecommendedSchemes(email);
    }

    @GetMapping("/recommend/explain")
    public List<RecommendationResponse> getRecommendationWithReasons(HttpServletRequest request) {

        String authHeader = request.getHeader("Authorization");
        String token = authHeader.substring(7);

        String email = jwtService.extractUsername(token);

        return schemeService.getRecommendationWithReasons(email);
    }
}