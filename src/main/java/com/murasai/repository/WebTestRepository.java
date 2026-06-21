package com.murasai.repository;

import com.murasai.entity.WebTestEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WebTestRepository extends JpaRepository<WebTestEntity, Long> {
    List<WebTestEntity> findByUserIdOrderByIdAsc(Long userId);
}
