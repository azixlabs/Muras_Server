# CLAUDE.md — Muras_Server (backend, JUPITER)

Часть платформы **MurasAI ENGP**. Frontend — репозиторий `MurasAI` (AURORA).

**Документация платформы целиком (аудит, архитектура, ADR, backlog, прогресс) хранится в репозитории `MurasAI`, папка `docs/`.** Перед любой работой прочитайте `MurasAI/docs/PROGRESS.md`. Здесь — только то, что нужно для работы с этим репозиторием.

## Стек

Spring Boot 4.0.4 (Spring Framework 7, Spring Security 7, Hibernate 7), Java 17 (рекомендуется 21), PostgreSQL, Flyway, Lombok, Maven Wrapper.

## Команды

```bash
./mvnw -DskipTests package        # сборка
./mvnw test                       # сейчас требует PostgreSQL на localhost:5432 (AUDIT QA-01)
./mvnw spring-boot:run            # нужна PostgreSQL: DB_HOST, DB_PORT, DB_NAME, DB_USER, DB_PASSWORD
```

Профиль `dev` (H2) сломан — H2 не поддерживает `TIMESTAMPTZ` (AUDIT DB-05). Используйте PostgreSQL. `docker-compose.yml`, на который ссылается README, отсутствует (будет в Phase 1).

Переменные: `GROQ_API_KEY` (AI-чат), `CORS_ORIGINS` (сейчас не читается — origins заданы в `application.properties`), `DB_*`.

## Структура (текущая)

`com.murasai.{config,controller,dto,entity,repository,security,service}` — слоистая. `UserDataService` обслуживает почти все эндпоинты демо-данными. Миграция — `src/main/resources/db/migration/V1__schema.sql`.

Целевая структура — модули Spring Modulith (`MurasAI/docs/adr/0001-modular-monolith-spring-modulith.md`).

## Известные критические проблемы (не усугублять)

- CORS разрешает credentials с любого `*.vercel.app` (SEC-01).
- `DemoDataSeeder` создаёт `student@muras.ai` / `password123` в любом профиле (SEC-02).
- Нет rate limiting входа, CSRF выключен, нет ротации сессии (SEC-03, SEC-04, SEC-08).
- `POST /api/tests/generate` возвращает фиктивные баллы (MOCK-03).
Исправления — `MurasAI/docs/BACKLOG.md`, раздел P0 (требуют согласования).

## Правила разработки

- Работа по фазам и backlog из `MurasAI/docs`. Решения — ADR там же.
- Перед этапом: изучить код, зависимости, риски, короткий план. После: сборка, тесты, проверка миграций на PostgreSQL; обновить docs, BACKLOG, PROGRESS.
- Миграции только аддитивные (expand → migrate → contract); **никаких разрушительных миграций** и удаления данных без подтверждения владельца. Существующие `V*` не редактировать.
- Авторизация — только на сервере; tenant context — из проверенного membership, не из запроса.
- Не логировать пароли, токены, cookie, ID сессий, оценки, тексты AI-диалогов.
- Не передавать ПДн учащихся внешним AI-провайдерам без согласованного правового основания.
- Не утверждать, что проверки прошли, если они не запускались. Не генерировать фиктивные результаты.
