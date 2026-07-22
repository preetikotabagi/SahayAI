package com.sahayai.repository;

import com.sahayai.entity.Favorite;
import com.sahayai.entity.Scheme;
import com.sahayai.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FavoriteRepository extends JpaRepository<Favorite, Long> {

    List<Favorite> findByUser(User user);

    Optional<Favorite> findByUserAndScheme(User user, Scheme scheme);
}