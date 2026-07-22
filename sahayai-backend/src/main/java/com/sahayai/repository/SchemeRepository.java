package com.sahayai.repository;

import java.util.List;
import com.sahayai.entity.Scheme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SchemeRepository extends JpaRepository<Scheme, Long> {
    List<Scheme> findBySchemeNameContainingIgnoreCase(String schemeName);
    List<Scheme> findByStateIgnoreCase(String state);
    List<Scheme> findByStateOrState(String state, String india);
}