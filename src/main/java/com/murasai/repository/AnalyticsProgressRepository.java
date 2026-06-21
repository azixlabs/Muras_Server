package com.murasai.repository;

import com.murasai.entity.AnalyticsProgressEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnalyticsProgressRepository extends JpaRepository<AnalyticsProgressEntity, Long> {
    List<AnalyticsProgressEntity> findByUserIdOrderByWeekOrderAsc(Long userId);
}
