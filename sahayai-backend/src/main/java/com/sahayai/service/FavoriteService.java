package com.sahayai.service;

import com.sahayai.entity.Scheme;

import java.util.List;

public interface FavoriteService {

    void addFavorite(Long schemeId, String email);

    List<Scheme> getFavoriteSchemes(String email);

    void removeFavorite(Long schemeId, String email);
}