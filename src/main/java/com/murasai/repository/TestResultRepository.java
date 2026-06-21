package com.murasai.repository;

import com.murasai.entity.TestResultEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TestResultRepository extends JpaRepository<TestResultEntity, Long> {
    List<TestResultEntity> findByUserIdOrderByIdAsc(Long userId);
}
