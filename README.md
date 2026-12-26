# Team Standards Project Practicum - Resolved Conflict

Individual skills practicum repository for Experiments 1–5.

## Structure
- `demo/` — Spring Boot 3 + MyBatis + MySQL backend
- `user-frontend/` — Vue 3 + Vite + Axios frontend

## Backend setup
1. Create MySQL database `team_practicum` and table `user`.
2. Copy `demo/src/main/resources/application.yml.example` to `application.yml` and set your MySQL password.
3. Run `mvn spring-boot:run` in `demo/`.

## Frontend setup
```cmd
cd user-frontend
npm install
npm run dev
