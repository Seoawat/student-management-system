# Student Management System

REST API для управления студентами, факультетами и аватарками. Учебный проект для отработки навыков Middle Backend Java.

Стек
- Java 24 (Corretto)
- Spring Boot 4
- Spring Data JPA + Hibernate
- PostgreSQL
- Docker
- Maven
- Liquibase (миграции БД)
- Swagger/OpenAPI 3 (документация API)
- Lombok
- SLF4J + Logback (логирование)

1. База данных
docker run -d --name hogwarts-db \
  -e POSTGRES_USER=student \
  -e POSTGRES_PASSWORD=student \
  -e POSTGRES_DB=hogwarts \
  -p 5432:5432 \
  postgres:15

Ключевые технические решения:
Асинхронность (@Async)
Загрузка файлов вынесена в фоновый поток. Клиент мгновенно получает 202 Accepted, не дожидаясь записи в БД. Решена проблема очистки временных файлов Tomcat передачей byte[] из контроллера.
Stream API
Современная обработка коллекций: фильтрация, преобразование и агрегация данных без императивных циклов.
Логирование
Структурированные логи через SLF4J/Logback. Разделение уровней INFO (бизнес-события) и ERROR (сбои).
Миграции БД
Liquibase управляет версионностью схемы. Структура БД синхронизируется автоматически при запуске.
Валидация
Проверка входящих данных на уровне DTO/Entities перед сохранением.
REST API
Полное покрытие CRUD-операций, корректные HTTP-статусы (200, 201, 202, 404, 500).
