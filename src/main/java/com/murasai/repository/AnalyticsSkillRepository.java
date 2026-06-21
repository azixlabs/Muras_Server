package com.murasai.repository;

import com.murasai.entity.AnalyticsSkillEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnalyticsSkillRepository extends JpaRepository<AnalyticsSkillEntity, Long> {
    List<AnalyticsSkillEntity> findByUserIdOrderByIdAsc(Long userId);
}
