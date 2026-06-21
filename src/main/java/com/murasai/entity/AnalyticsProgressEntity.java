package com.murasai.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "analytics_progress")
@Getter
@Setter
public class AnalyticsProgressEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "week_order", nullable = false)
    private int weekOrder;

    @Column(nullable = false)
    private int score;
}
