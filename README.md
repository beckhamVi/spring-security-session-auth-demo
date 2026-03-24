# Spring Security Session Auth Demo

Simple Spring Boot project to practice authentication using Spring Security.

It uses session-based authentication with role-based access control and a custom login configuration.

## Features

- Session-based authentication (HttpSession)
- In-memory users
- Roles: ADMIN and CLIENT
- Password encryption with BCrypt
- Custom login and redirect after authentication

## Default Users

- Ram / Ram123 (ADMIN)
- Alice / Alice123 (CLIENT)

## Endpoints

- /admin/** → ADMIN only
- /client/** → CLIENT only
- /login → custom login page

## Run

```bash
./gradlew bootRun