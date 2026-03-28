# Silver Sniffle - Shared Journal App

## Project Overview
A shared group journal web app where multiple users can create and read journal entries, reply to entries, and react with doodles.

## Tech Stack
- **Language:** Java 21
- **Framework:** Spring Boot 4.0.3
- **Database:** PostgreSQL 18
- **Build Tool:** Maven (via mvnw wrapper)
- **IDE:** VS Code
- **API Testing:** Postman

## Project Structure
src/main/java/com/dominicyoung/journal/
├── Entity Classes (data models)
│   ├── User.java        - Represents a user (penName, email, password)
│   ├── Entry.java       - Represents a journal entry (content, author, date)
│   └── Journal.java     - Represents a journal (entries, writers)
├── Repository Interfaces (database access)
│   ├── UserRepository.java
│   ├── EntryRepository.java
│   └── JournalRepository.java
└── Controllers (API endpoints)
    ├── UserController.java    - GET /users, POST /users
    └── EntryController.java   - GET /entries, POST /entries

## Current Status
- Core entities set up with JPA annotations
- Repositories wired up and recognized by Spring Boot
- Basic GET and POST endpoints working for Users and Entries
- App runs on localhost:8080

## What's Next
- [ ] Add service layer (EntryService, UserService, JournalService)
- [ ] Add PUT and DELETE endpoints
- [ ] Build JournalController
- [ ] Auto set date on entry creation
- [ ] Handle password security
- [ ] Build frontend
- [ ] Set up AWS

## Key Commands
- Start app: `.\mvnw spring-boot:run`
- Connect to PostgreSQL: `& "C:\Program Files\PostgreSQL\18\bin\psql.exe" -U postgres`
- Switch branches: `git switch branch-name`
- Merge to main: `git checkout main` → `git merge dev` → `git push origin main`