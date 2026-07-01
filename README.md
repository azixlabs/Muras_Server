# MurasAI Backend

Spring Boot API для LMS-фронтенда (`muras_ai`).

## Запуск

1. PostgreSQL:

```bash
docker compose up -d
```

2. Backend (из папки `murasai-backend`):

```bash
# С PostgreSQL (docker compose up -d)
./mvnw spring-boot:run

# Без Docker — встроенная H2 (dev-профиль)
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

API: `http://localhost:8080`

## Демо-аккаунт

- Email: `student@muras.ai`
- Пароль: `password123`

## Переменные окружения

| Переменная | Описание |
|------------|----------|
| `GROQ_API_KEY` | Ключ Groq для AI-чата |
| `CORS_ORIGINS` | Origins фронтенда (по умолчанию `http://localhost:3000`) |
| `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER`, `DB_PASSWORD` | PostgreSQL |
[]()
## API

    | Метод | Путь | Описание |
    |-------|------|----------|
    | POST | `/api/auth/login` | Вход (текст `Login success`) |
    | GET | `/api/auth/me` | Сессия (`Not logged in` или имя) |
    | POST | `/api/auth/logout` | Выход |
    | GET | `/api/user/profile` | Профиль |
    | GET | `/api/stats` | Статистика дашборда |
    | GET | `/api/analytics` | Аналитика + данные графиков |
    | GET | `/api/schedule?date=YYYY-MM-DD` | Расписание |
    | GET | `/api/study-plan` | План обучения |
    | GET | `/api/tests` | Список тестов |
    | POST | `/api/tests/generate` | Создать тест |
    | GET | `/api/web-tests` | Веб-тесты |
    | POST | `/api/chat` | AI-чат |
    
    Все эндпоинты кроме `/api/auth/login` и `/api/auth/me` требуют cookie-сессию (`credentials: include`).
