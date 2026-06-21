package com.murasai.config;

import com.murasai.entity.*;
import com.murasai.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class DemoDataSeeder implements ApplicationRunner {

    private final UserRepository userRepository;
    private final UserStatsRepository userStatsRepository;
    private final StudyPlanItemRepository studyPlanItemRepository;
    private final TestResultRepository testResultRepository;
    private final WebTestRepository webTestRepository;
    private final ScheduleLessonRepository scheduleLessonRepository;
    private final ScheduleEventRepository scheduleEventRepository;
    private final ScheduleEventDayRepository scheduleEventDayRepository;
    private final AnalyticsProgressRepository analyticsProgressRepository;
    private final AnalyticsSubjectRepository analyticsSubjectRepository;
    private final AnalyticsSkillRepository analyticsSkillRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        if (userRepository.existsByEmailIgnoreCase("student@muras.ai")) {
            return;
        }

        UserEntity user = new UserEntity();
        user.setEmail("student@muras.ai");
        user.setPasswordHash(passwordEncoder.encode("password123"));
        user.setDisplayName("Aziret O");
        user.setAvatarColor("6366F1");
        user = userRepository.save(user);
        Long userId = user.getId();

        UserStatsEntity stats = new UserStatsEntity();
        stats.setUser(user);
        stats.setAvgScorePercent(82);
        stats.setAiRatingKey("advanced");
        stats.setTestsCompleted(24);
        stats.setLearningHours(12);
        stats.setAiGrade("A+");
        userStatsRepository.save(stats);

        seedStudyPlan(userId);
        seedTestResults(userId);
        seedWebTests(userId);
        seedSchedule(userId);
        seedScheduleEvents(userId);
        seedAnalytics(userId);
    }

    private void seedStudyPlan(Long userId) {
        String[][] items = {
                {"day1", "task1", "true"},
                {"day2", "task2", "true"},
                {"day3", "task3", "false"},
                {"day4", "task4", "false"},
                {"day5", "task5", "false"},
        };
        for (int i = 0; i < items.length; i++) {
            StudyPlanItemEntity item = new StudyPlanItemEntity();
            item.setUserId(userId);
            item.setSortOrder(i);
            item.setDayKey(items[i][0]);
            item.setTaskKey(items[i][1]);
            item.setCompleted(Boolean.parseBoolean(items[i][2]));
            studyPlanItemRepository.save(item);
        }
    }

    private void seedTestResults(Long userId) {
        saveTest(userId, "Algebra", 85);
        saveTest(userId, "Physics", 78);
        saveTest(userId, "Biology", 91);
    }

    private void saveTest(Long userId, String title, int score) {
        TestResultEntity entity = new TestResultEntity();
        entity.setUserId(userId);
        entity.setTitleKey(title);
        entity.setScorePercent(score);
        testResultRepository.save(entity);
    }

    private void seedWebTests(Long userId) {
        saveWebTest(userId, "Algebra", "Medium", 70);
        saveWebTest(userId, "Physics", "Hard", 40);
        saveWebTest(userId, "History", "Easy", 100);
    }

    private void saveWebTest(Long userId, String title, String difficulty, int progress) {
        WebTestEntity entity = new WebTestEntity();
        entity.setUserId(userId);
        entity.setTitleKey(title);
        entity.setDifficultyKey(difficulty);
        entity.setProgressPercent(progress);
        webTestRepository.save(entity);
    }

    private void seedSchedule(Long userId) {
        // Monday (0)
        saveLesson(userId, 0, "08:00", "08:45", "math", "201", "lecture", "bg-blue-500");
        saveLesson(userId, 0, "09:00", "09:45", "physics", "305", "seminar", "bg-violet-500");
        saveLesson(userId, 0, "10:00", "10:45", "english", "112", "lecture", "bg-emerald-500");
        saveLesson(userId, 0, "11:00", "11:45", "chemistry", "410", "lab", "bg-cyan-500");
        saveLesson(userId, 0, "13:00", "13:45", "history", "208", "lecture", "bg-amber-500");
        saveLesson(userId, 0, "14:00", "14:45", "biology", "315", "seminar", "bg-teal-500");
        // Tuesday (1)
        saveLesson(userId, 1, "08:00", "09:30", "algebra", "201", "lecture", "bg-indigo-500");
        saveLesson(userId, 1, "09:40", "11:10", "history", "208", "seminar", "bg-amber-500");
        saveLesson(userId, 1, "11:20", "12:50", "biology", "315", "lab", "bg-teal-500");
        // Wednesday (2)
        saveLesson(userId, 2, "08:00", "09:30", "geometry", "201", "lecture", "bg-sky-500");
        saveLesson(userId, 2, "09:40", "11:10", "pe", "Спортзал", "seminar", "bg-pink-500");
        saveLesson(userId, 2, "11:20", "12:50", "chemistry", "410", "lab", "bg-cyan-500");
        // Thursday (3)
        saveLesson(userId, 3, "08:00", "09:30", "literature", "112", "lecture", "bg-yellow-500");
        saveLesson(userId, 3, "09:40", "11:10", "computer", "404", "lab", "bg-blue-600");
        // Friday (4)
        saveLesson(userId, 4, "08:00", "09:30", "math", "201", "lecture", "bg-blue-500");
        saveLesson(userId, 4, "09:40", "11:10", "physics", "305", "seminar", "bg-violet-500");
        saveLesson(userId, 4, "11:20", "12:50", "english", "112", "lecture", "bg-emerald-500");
    }

    private void saveLesson(
            Long userId,
            int day,
            String start,
            String end,
            String subject,
            String room,
            String type,
            String accent
    ) {
        ScheduleLessonEntity lesson = new ScheduleLessonEntity();
        lesson.setUserId(userId);
        lesson.setDayOfWeek(day);
        lesson.setStartTime(start);
        lesson.setEndTime(end);
        lesson.setSubjectKey(subject);
        lesson.setRoom(room);
        lesson.setLessonType(type);
        lesson.setAccentClass(accent);
        scheduleLessonRepository.save(lesson);
    }

    private void seedScheduleEvents(Long userId) {
        saveEvent(userId, "mathTest", 10, 3, "📐", "bg-blue-500/20 text-blue-400");
        saveEvent(userId, "physicsLab", 14, 3, "⚛️", "bg-violet-500/20 text-violet-400");
        saveEvent(userId, "englishEssay", 18, 3, "📝", "bg-emerald-500/20 text-emerald-400");

        for (int day : new int[]{3, 10, 17, 24, 26}) {
            ScheduleEventDayEntity dot = new ScheduleEventDayEntity();
            dot.setUserId(userId);
            dot.setEventDay(day);
            scheduleEventDayRepository.save(dot);
        }
    }

    private void saveEvent(Long userId, String titleKey, int day, int month, String icon, String color) {
        ScheduleEventEntity event = new ScheduleEventEntity();
        event.setUserId(userId);
        event.setTitleKey(titleKey);
        event.setEventDay(day);
        event.setEventMonth(month);
        event.setIcon(icon);
        event.setColorClass(color);
        scheduleEventRepository.save(event);
    }

    private void seedAnalytics(Long userId) {
        int[] progressScores = {60, 72, 78, 85};
        for (int i = 0; i < progressScores.length; i++) {
            AnalyticsProgressEntity p = new AnalyticsProgressEntity();
            p.setUserId(userId);
            p.setWeekOrder(i + 1);
            p.setScore(progressScores[i]);
            analyticsProgressRepository.save(p);
        }

        String[][] subjects = {
                {"Math", "85", "0"},
                {"Physics", "70", "1"},
                {"Biology", "92", "2"},
                {"Chemistry", "75", "3"},
        };
        for (String[] s : subjects) {
            AnalyticsSubjectEntity subject = new AnalyticsSubjectEntity();
            subject.setUserId(userId);
            subject.setSubjectKey(s[0]);
            subject.setScore(Integer.parseInt(s[1]));
            subject.setColorIndex(Integer.parseInt(s[2]));
            analyticsSubjectRepository.save(subject);
        }

        String[][] skills = {
                {"Logic", "85"},
                {"Creativity", "75"},
                {"Memory", "90"},
                {"Speed", "70"},
                {"Analysis", "88"},
        };
        for (String[] s : skills) {
            AnalyticsSkillEntity skill = new AnalyticsSkillEntity();
            skill.setUserId(userId);
            skill.setSkillKey(s[0]);
            skill.setValue(Integer.parseInt(s[1]));
            analyticsSkillRepository.save(skill);
        }
    }
}
