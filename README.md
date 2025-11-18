
# Appointment Booking System (Skeleton)

This repo contains a skeleton React + Spring Boot appointment booking system.

## Backend
- Spring Boot (Maven)
- H2 in-memory DB
- Simple REST controllers:
  - /api/auth (register/login)
  - /api/services
  - /api/providers
  - /api/appointments

Run:
```
cd backend
./mvnw spring-boot:run
```

## Frontend
- Vite + React
Run:
```
cd frontend
npm install
npm run dev
```

API base for the frontend is `http://localhost:8080/api` by default.

This is a starter skeleton intended for local development and quick extension.
