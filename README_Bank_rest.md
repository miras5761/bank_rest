# Система управления банковскими картами

REST-приложение для управления банковскими картами.  
Проект разработан на **Spring Boot**, использует **PostgreSQL**, **Liquibase** для миграций, и **Swagger UI** для документации API.

---

## Технологии

- **Java 17**
- **Spring Boot 3**
- **Spring Web / Data JPA / Security**
- **PostgreSQL**
- **Liquibase**
- **Swagger / OpenAPI**
- **JUnit / Mockito**

---

## Требования
-  
- **Java 17+**
-  **Maven 3.8+**
-  **PostgreSQL 14+**

---

## Настройка базы данных

1. Создай базу данных (например, `bank_rest`):

   ```sql
   CREATE DATABASE bank_rest;
2. По умолчанию создается один пользователь с ролью админ с паролем admin123, с помощью этого пароля и email, получаем jwt token и получаю доступ ко всем методам в контроллере.
