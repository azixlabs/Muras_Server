package com.murasai.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "web_tests")
@Getter
@Setter
public class WebTestEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "title_key", nullable = false)
    private String titleKey;

    @Column(name = "difficulty_key", nullable = false)
    private String difficultyKey;

    @Column(name = "progress_percent", nullable = false)
    private int progressPercent;
}
