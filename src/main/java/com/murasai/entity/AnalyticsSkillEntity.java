package com.murasai.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "analytics_skills")
@Getter
@Setter
public class AnalyticsSkillEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "skill_key", nullable = false)
    private String skillKey;

    @Column(nullable = false)
    private int value;
}
