package com.sahayai.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sahayai.entity.User;
import com.sahayai.entity.UserProfile;

public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {

    Optional<UserProfile> findByUser(User user);

}