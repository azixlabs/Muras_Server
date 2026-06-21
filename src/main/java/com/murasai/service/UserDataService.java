package com.murasai.service;

import com.murasai.dto.*;
import com.murasai.entity.*;
import com.murasai.repository.*;
import com.murasai.security.CurrentUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserDataService {

    private final CurrentUserService currentUserService;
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

    @Transactional(readOnly = true)
    public UserProfileDto getProfile() {
        Long userId = currentUserService.requireUserId();
        UserEntity user = userRepository.findById(userId).orElseThrow();
        UserStatsEntity stats = userStatsRepository.findById(userId).orElseThrow();
        return new UserProfileDto(
                user.getDisplayName(),
                user.getAvatarColor(),
                user.getEmail(),
                stats.getAiRatingKey(),
                stats.getAiGrade()
        );
    }

    @Transactional(readOnly = true)
    public StatsDto getStats() {
        UserStatsEntity stats = userStatsRepository.findById(currentUserService.requireUserId()).orElseThrow();
        return toStatsDto(stats);
    }

    @Transactional(readOnly = true)
    public AnalyticsDto getAnalytics() {
        Long userId = currentUserService.requireUserId();
        UserStatsEntity stats = userStatsRepository.findById(userId).orElseThrow();

        List<ProgressPointDto> progress = analyticsProgressRepository.findByUserIdOrderByWeekOrderAsc(userId)
                .stream()
                .map(p -> new ProgressPointDto(p.getWeekOrder(), p.getScore()))
                .toList();

        List<SubjectScoreDto> subjects = analyticsSubjectRepository.findByUserIdOrderByColorIndexAsc(userId)
                .stream()
                .map(s -> new SubjectScoreDto(s.getSubjectKey(), s.getScore(), s.getColorIndex()))
                .toList();

        List<SkillPointDto> skills = analyticsSkillRepository.findByUserIdOrderByIdAsc(userId)
                .stream()
                .map(s -> new SkillPointDto(s.getSkillKey(), s.getValue()))
                .toList();

        return new AnalyticsDto(toStatsDto(stats), progress, subjects, skills);
    }

    @Transactional(readOnly = true)
    public List<StudyPlanItemDto> getStudyPlan() {
        return studyPlanItemRepository.findByUserIdOrderBySortOrderAsc(currentUserService.requireUserId())
                .stream()
                .map(item -> new StudyPlanItemDto(item.getDayKey(), item.getTaskKey(), item.isCompleted(), item.getSortOrder()))
                .toList();
    }

    @Transactional(readOnly = true)
    public List<TestResultDto> getTests() {
        return testResultRepository.findByUserIdOrderByIdAsc(currentUserService.requireUserId())
                .stream()
                .map(t -> new TestResultDto(t.getTitleKey(), t.getScorePercent()))
                .toList();
    }

    @Transactional(readOnly = true)
    public List<WebTestDto> getWebTests() {
        return webTestRepository.findByUserIdOrderByIdAsc(currentUserService.requireUserId())
                .stream()
                .map(t -> new WebTestDto(t.getTitleKey(), t.getDifficultyKey(), t.getProgressPercent()))
                .toList();
    }

    @Transactional
    public TestResultDto generateTest(GenerateTestRequest request) {
        Long userId = currentUserService.requireUserId();
        String titleKey = mapTopicToTitleKey(request.topic());
        String diff = request.difficulty().toLowerCase();
        int score = 80;
        if (diff.contains("easy") || diff.contains("лёгк") || diff.contains("легк") || diff.contains("жең")) {
            score = 88;
        } else if (diff.contains("hard") || diff.contains("слож") || diff.contains("қиын")) {
            score = 72;
        }

        TestResultEntity entity = new TestResultEntity();
        entity.setUserId(userId);
        entity.setTitleKey(titleKey);
        entity.setScorePercent(score);
        testResultRepository.save(entity);

        UserStatsEntity stats = userStatsRepository.findById(userId).orElseThrow();
        stats.setTestsCompleted(stats.getTestsCompleted() + 1);
        userStatsRepository.save(stats);

        return new TestResultDto(titleKey, score);
    }

    @Transactional(readOnly = true)
    public ScheduleDto getSchedule(LocalDate date) {
        Long userId = currentUserService.requireUserId();
        int dayOfWeek = toScheduleDayIndex(date != null ? date : LocalDate.now());

        List<ScheduleLessonDto> lessons = scheduleLessonRepository
                .findByUserIdAndDayOfWeekOrderByStartTimeAsc(userId, dayOfWeek)
                .stream()
                .map(this::toLessonDto)
                .toList();

        List<ScheduleEventDto> events = scheduleEventRepository.findByUserIdOrderByEventMonthAscEventDayAsc(userId)
                .stream()
                .map(e -> new ScheduleEventDto(e.getId(), e.getTitleKey(), e.getEventDay(), e.getEventMonth(), e.getIcon(), e.getColorClass()))
                .toList();

        List<Integer> eventDays = scheduleEventDayRepository.findByUserId(userId)
                .stream()
                .map(ScheduleEventDayEntity::getEventDay)
                .toList();

        return new ScheduleDto(dayOfWeek, lessons, events, eventDays);
    }

    private ScheduleLessonDto toLessonDto(ScheduleLessonEntity lesson) {
        return new ScheduleLessonDto(
                lesson.getId(),
                lesson.getStartTime(),
                lesson.getEndTime(),
                lesson.getSubjectKey(),
                lesson.getRoom(),
                lesson.getLessonType(),
                lesson.getAccentClass()
        );
    }

    private StatsDto toStatsDto(UserStatsEntity stats) {
        return new StatsDto(
                stats.getAvgScorePercent(),
                stats.getAiRatingKey(),
                stats.getTestsCompleted(),
                stats.getLearningHours(),
                stats.getAiGrade()
        );
    }

    /** Monday=0 .. Friday=4 (matches frontend week strip). */
    public static int toScheduleDayIndex(LocalDate date) {
        DayOfWeek dow = date.getDayOfWeek();
        int value = dow.getValue();
        if (value >= DayOfWeek.MONDAY.getValue() && value <= DayOfWeek.FRIDAY.getValue()) {
            return value - 1;
        }
        return 0;
    }

    private String mapTopicToTitleKey(String topic) {
        String lower = topic.toLowerCase();
        if (lower.contains("физ") || lower.contains("phys")) return "Physics";
        if (lower.contains("био") || lower.contains("bio")) return "Biology";
        if (lower.contains("ист") || lower.contains("hist")) return "History";
        if (lower.contains("хим") || lower.contains("chem")) return "Chemistry";
        if (lower.contains("анг") || lower.contains("english")) return "English";
        return "Algebra";
    }
}
