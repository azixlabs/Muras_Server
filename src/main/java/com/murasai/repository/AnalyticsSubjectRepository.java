package com.murasai.repository;

import com.murasai.entity.AnalyticsSubjectEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnalyticsSubjectRepository extends JpaRepository<AnalyticsSubjectEntity, Long> {
    List<AnalyticsSubjectEntity> findByUserIdOrderByColorIndexAsc(Long userId);
}
