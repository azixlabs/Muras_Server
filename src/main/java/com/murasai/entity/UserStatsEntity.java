package com.murasai.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "user_stats")
@Getter
@Setter
public class UserStatsEntity {

    @Id
    @Column(name = "user_id")
    private Long userId;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "user_id")
    private UserEntity user;

    @Column(name = "avg_score_percent", nullable = false)
    private int avgScorePercent;

    @Column(name = "ai_rating_key", nullable = false)
    private String aiRatingKey;

    @Column(name = "tests_completed", nullable = false)
    private int testsCompleted;

    @Column(name = "learning_hours", nullable = false)
    private int learningHours;

    @Column(name = "ai_grade", nullable = false)
    private String aiGrade;
}
