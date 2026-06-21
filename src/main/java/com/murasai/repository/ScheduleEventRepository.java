package com.murasai.repository;

import com.murasai.entity.ScheduleEventEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScheduleEventRepository extends JpaRepository<ScheduleEventEntity, Long> {
    List<ScheduleEventEntity> findByUserIdOrderByEventMonthAscEventDayAsc(Long userId);
}
