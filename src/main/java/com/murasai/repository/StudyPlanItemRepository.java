package com.murasai.repository;

import com.murasai.entity.StudyPlanItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudyPlanItemRepository extends JpaRepository<StudyPlanItemEntity, Long> {
    List<StudyPlanItemEntity> findByUserIdOrderBySortOrderAsc(Long userId);
}
