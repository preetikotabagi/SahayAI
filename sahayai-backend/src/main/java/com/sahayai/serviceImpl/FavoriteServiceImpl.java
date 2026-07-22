package com.sahayai.serviceImpl;

import com.sahayai.entity.Favorite;
import com.sahayai.entity.Scheme;
import com.sahayai.entity.User;
import com.sahayai.repository.FavoriteRepository;
import com.sahayai.repository.SchemeRepository;
import com.sahayai.repository.UserRepository;
import com.sahayai.service.FavoriteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FavoriteServiceImpl implements FavoriteService {

    private final FavoriteRepository favoriteRepository;
    private final UserRepository userRepository;
    private final SchemeRepository schemeRepository;

    @Override
    public void addFavorite(Long schemeId, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Scheme scheme = schemeRepository.findById(schemeId)
                .orElseThrow(() -> new RuntimeException("Scheme not found"));

        if (favoriteRepository.findByUserAndScheme(user, scheme).isPresent()) {
            throw new RuntimeException("Scheme already added to favorites");
        }

        Favorite favorite = Favorite.builder()
                .user(user)
                .scheme(scheme)
                .build();

        favoriteRepository.save(favorite);
    }

    @Override
    public List<Scheme> getFavoriteSchemes(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return favoriteRepository.findByUser(user)
                .stream()
                .map(Favorite::getScheme)
                .toList();
    }

    @Override
    public void removeFavorite(Long schemeId, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Scheme scheme = schemeRepository.findById(schemeId)
                .orElseThrow(() -> new RuntimeException("Scheme not found"));

        Favorite favorite = favoriteRepository.findByUserAndScheme(user, scheme)
                .orElseThrow(() -> new RuntimeException("Favorite not found"));

        favoriteRepository.delete(favorite);
    }
}