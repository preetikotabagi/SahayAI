package com.sahayai.repository;

import com.sahayai.entity.Application;
import com.sahayai.entity.Scheme;
import com.sahayai.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import com.sahayai.entity.ApplicationStatus;


import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {

    List<Application> findByUser(User user);

    Optional<Application> findByUserAndScheme(User user, Scheme scheme);

    long countByStatus(ApplicationStatus status);
}