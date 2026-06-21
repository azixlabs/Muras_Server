package com.murasai.repository;

import com.murasai.entity.UserStatsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserStatsRepository extends JpaRepository<UserStatsEntity, Long> {
}
