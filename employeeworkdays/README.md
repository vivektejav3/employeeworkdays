# Employee Vacation Tracking API

## Overview

This is a Spring Boot REST API that manages employee vacation accrual and vacation usage.

The application supports three employee types:

* Hourly Employee
* Salaried Employee
* Manager

The application initializes 10 employees of each type on startup and stores them in memory using a HashMap. No database is required.

---

## Business Rules

### Work Year

A work year consists of 260 workdays.

### Vacation Accrual

| Employee Type     | Vacation Days Per Year |
| ----------------- | ---------------------- |
| Hourly Employee   | 10                     |
| Salaried Employee | 15                     |
| Manager           | 30                     |

Vacation is accrued proportionally based on the number of days worked.

Formula:

Vacation Earned = (Yearly Vacation Days / 260) × Days Worked

### Validation Rules

* Days worked must be between 0 and 260.
* Vacation balance cannot be negative.
* Employees cannot take more vacation than currently available.

---

## Technologies Used

* Java 17
* Spring Boot
* Maven
* JUnit 5

---

## API Endpoints

### Get All Employees

GET /employees

Example:

GET http://localhost:8080/employees

---

### Record Work Days

POST /employees/{id}/work?days={daysWorked}

Example:

POST http://localhost:8080/employees/1/work?days=130

---

### Take Vacation

POST /employees/{id}/vacation?days={vacationDays}

Example:

POST http://localhost:8080/employees/1/vacation?days=2

---

## Sample Flow

1. Retrieve employees

GET /employees

2. Employee works 130 days

POST /employees/1/work?days=130

Vacation balance becomes 5.0 days.

3. Employee takes 2 vacation days

POST /employees/1/vacation?days=2

Remaining vacation balance becomes 3.0 days.

---

## Running the Application

Build:

mvn clean install

Run:

mvn spring-boot:run

Application starts on:

http://localhost:8080

---

## Running Tests

mvn test

---

## Assumptions

* Employee data is maintained in memory.
* Employee IDs are assigned automatically during startup.
* No database persistence is required.
* Managers are treated as salaried employees with a higher vacation accrual rate.
