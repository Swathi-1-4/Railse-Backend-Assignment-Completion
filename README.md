# Workforce Management API

A simplified backend system for managing workforce tasks — built as part of a backend engineer challenge.

## Features Implemented

### Bug Fixes
- Duplicate Task on Reassignment — Old task is now marked `CANCELLED` instead of duplicated.
- Cancelled Tasks in View — Tasks marked `CANCELLED` are excluded from fetch APIs.

### New Features
- Smart Daily View — Shows all active tasks within a range + still-open past tasks.
- Task Priority Support — Set and fetch tasks by `HIGH`, `MEDIUM`, `LOW` priority.
- Comments & Activity Log — Add free-text comments and view full history on each task.

## Tech Stack
- Java 17
- Spring Boot 3.0.4
- Gradle
- Lombok
- MapStruct (optional)
- In-Memory Repositories (No DB required)

## API Highlights

- POST /tasks — Create a new task
- PATCH /tasks/{id}/priority — Update priority
- GET /tasks/priority/HIGH — Get tasks by priority
- GET /tasks/smart-view — Smart daily task view
- POST /tasks/{id}/comment — Add comment
- GET /tasks/{id} — Get task details with history

## Video Demo
Link in SUBMISSION.md

## How to Run
```bash
./gradlew bootRun
```

Developed as part of a Backend Engineering Challenge. See SUBMISSION.md for more.
