package com.murasai.repository;

import com.murasai.entity.ScheduleLessonEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScheduleLessonRepository extends JpaRepository<ScheduleLessonEntity, Long> {
    List<ScheduleLessonEntity> findByUserIdAndDayOfWeekOrderByStartTimeAsc(Long userId, int dayOfWeek);
    List<ScheduleLessonEntity> findByUserIdOrderByDayOfWeekAscStartTimeAsc(Long userId);
}
