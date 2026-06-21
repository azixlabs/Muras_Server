CREATE TABLE users (
    id              BIGSERIAL PRIMARY KEY,
    email           VARCHAR(255) NOT NULL UNIQUE,
    password_hash   VARCHAR(255) NOT NULL,
    display_name    VARCHAR(255) NOT NULL,
    avatar_color    VARCHAR(16) NOT NULL DEFAULT '6366F1',
    created_at      TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE user_stats (
    user_id             BIGINT PRIMARY KEY REFERENCES users(id) ON DELETE CASCADE,
    avg_score_percent   INT NOT NULL DEFAULT 0,
    ai_rating_key       VARCHAR(32) NOT NULL DEFAULT 'advanced',
    tests_completed     INT NOT NULL DEFAULT 0,
    learning_hours      INT NOT NULL DEFAULT 0,
    ai_grade            VARCHAR(8) NOT NULL DEFAULT 'A+'
);

CREATE TABLE study_plan_items (
    id          BIGSERIAL PRIMARY KEY,
    user_id     BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    sort_order  INT NOT NULL,
    day_key     VARCHAR(64) NOT NULL,
    task_key    VARCHAR(64) NOT NULL,
    completed   BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE test_results (
    id              BIGSERIAL PRIMARY KEY,
    user_id         BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    title_key       VARCHAR(64) NOT NULL,
    score_percent   INT NOT NULL
);

CREATE TABLE web_tests (
    id                  BIGSERIAL PRIMARY KEY,
    user_id             BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    title_key           VARCHAR(64) NOT NULL,
    difficulty_key      VARCHAR(16) NOT NULL,
    progress_percent    INT NOT NULL DEFAULT 0
);

CREATE TABLE schedule_lessons (
    id              BIGSERIAL PRIMARY KEY,
    user_id         BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    day_of_week     INT NOT NULL,
    start_time      VARCHAR(8) NOT NULL,
    end_time        VARCHAR(8) NOT NULL,
    subject_key     VARCHAR(32) NOT NULL,
    room            VARCHAR(64) NOT NULL,
    lesson_type     VARCHAR(16) NOT NULL,
    accent_class    VARCHAR(32) NOT NULL
);

CREATE TABLE schedule_events (
    id              BIGSERIAL PRIMARY KEY,
    user_id         BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    title_key       VARCHAR(64) NOT NULL,
    event_day       INT NOT NULL,
    event_month     INT NOT NULL,
    icon            VARCHAR(8) NOT NULL,
    color_class     VARCHAR(64) NOT NULL
);

CREATE TABLE schedule_event_days (
    user_id     BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    event_day   INT NOT NULL,
    PRIMARY KEY (user_id, event_day)
);

CREATE TABLE analytics_progress (
    id          BIGSERIAL PRIMARY KEY,
    user_id     BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    week_order  INT NOT NULL,
    score       INT NOT NULL
);

CREATE TABLE analytics_subjects (
    id              BIGSERIAL PRIMARY KEY,
    user_id         BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    subject_key     VARCHAR(32) NOT NULL,
    score           INT NOT NULL,
    color_index     INT NOT NULL DEFAULT 0
);

CREATE TABLE analytics_skills (
    id          BIGSERIAL PRIMARY KEY,
    user_id     BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    skill_key   VARCHAR(32) NOT NULL,
    value       INT NOT NULL
);

CREATE INDEX idx_study_plan_user ON study_plan_items(user_id);
CREATE INDEX idx_test_results_user ON test_results(user_id);
CREATE INDEX idx_web_tests_user ON web_tests(user_id);
CREATE INDEX idx_schedule_lessons_user_day ON schedule_lessons(user_id, day_of_week);
