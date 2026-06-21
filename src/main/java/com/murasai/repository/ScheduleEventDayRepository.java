package com.murasai.repository;

import com.murasai.entity.ScheduleEventDayEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScheduleEventDayRepository extends JpaRepository<ScheduleEventDayEntity, ScheduleEventDayEntity.Pk> {
    List<ScheduleEventDayEntity> findByUserId(Long userId);
}
