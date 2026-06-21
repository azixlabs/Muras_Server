package com.murasai.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "schedule_events")
@Getter
@Setter
public class ScheduleEventEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "title_key", nullable = false)
    private String titleKey;

    @Column(name = "event_day", nullable = false)
    private int eventDay;

    @Column(name = "event_month", nullable = false)
    private int eventMonth;

    @Column(nullable = false)
    private String icon;

    @Column(name = "color_class", nullable = false)
    private String colorClass;
}
