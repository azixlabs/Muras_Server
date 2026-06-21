package com.murasai.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "study_plan_items")
@Getter
@Setter
public class StudyPlanItemEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "sort_order", nullable = false)
    private int sortOrder;

    @Column(name = "day_key", nullable = false)
    private String dayKey;

    @Column(name = "task_key", nullable = false)
    private String taskKey;

    @Column(nullable = false)
    private boolean completed;
}
