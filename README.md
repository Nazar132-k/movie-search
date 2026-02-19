# Movie Search

Небольшое Spring Boot приложение для управления фильмами.
Использует PostgreSQL и Liquibase. Поддерживает запуск локально и через Docker.

---

## Требования

- Java 21
- Docker + Docker Compose
- (для локального запуска) PostgreSQL

---

## Запуск локально (без Docker)

### 1) Поднять PostgreSQL локально
Запусти PostgreSQL у себя на ПК 

Создай базу данных как у меня пёс:
- DB: `moviedb`
- user: `postgres`
- password: `Rust`
- port: `5433`


### 2) Собрать и запустить приложение
В корне проекта:

1) Чистим за прошлым запуском
 `./mvnw clean package`

2) Запустить контейнеры    
`docker compose up --build`
 
3) По желанию проверить      
` docker compose ps`

4) После запуска:
приложение: http://localhost:8080
база PostgreSQL: localhost:5433 

5) Остановить контейнеры:    docker compose down

6) Основные endpoints;
http://localhost:8080/api/films

         GET      - получить все фильмы

         GET      /{id} - получить фильм по id

         POST      - создать фильм

         PUT      /{id} - обновить фильм

         DELETE   /{id} - удалить фильм
         /sorted-by-year - получить все фильмы с сортировкой за годом
7) Всё хватит с вас.