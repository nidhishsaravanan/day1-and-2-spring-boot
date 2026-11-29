# Personal Finance Manager (FinTrack)

A Spring Boot weekly-assignment style project based on the folder layout shown in the reference screenshots, adapted to a Personal Finance Manager.

## Features
- Login protected with Spring Security form login
- Dashboard totals: income, expenses, balance
- Add, edit, list, and delete financial transactions
- Income / Expense transaction types
- Categories, dates, and optional notes
- H2 file-based database for persistence between restarts
- Thymeleaf views and responsive CSS styling

## Requirements
- Java 17+
- Maven 3.8+

## Run
1. Extract the project and open the `PersonalFinanceManager` folder in IntelliJ IDEA.
2. Wait for Maven dependencies to load.
3. Run `FinanceManagerApplication.java` or run `mvn spring-boot:run` in the project root.
4. Open http://localhost:8080/login

## Demo account
- Username: `financeuser`
- Password: `finance123`

## Pages
- `/dashboard` - income, expense, and balance overview
- `/transactions` - transaction history
- `/transactions/add` - create transaction

Database files are stored under `./data/`. H2 console is available at `/h2-console` (development use only).
