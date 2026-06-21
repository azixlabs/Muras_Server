package com.murasai.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "schedule_event_days")
@IdClass(ScheduleEventDayEntity.Pk.class)
@Getter
@Setter
public class ScheduleEventDayEntity {

    @Id
    @Column(name = "user_id")
    private Long userId;

    @Id
    @Column(name = "event_day")
    private int eventDay;

    @Getter
    @Setter
    public static class Pk implements Serializable {
        private Long userId;
        private int eventDay;
    }
}
