# Gym Fitness Center Management System

## Description

A Java Swing desktop prototype for gym account, membership, payment, attendance, and trainer workflows. The application demonstrates role-based navigation for users, trainers, and administrators with process-local demo data.

## Features

- User, trainer, and administrator login
- Validated user registration
- Membership domain operations
- Payment validation, duplicate-ID protection, and refund modeling
- Attendance tracking
- Trainer workout-plan assignment
- NetBeans GUI form support

## Technologies

- Java 17
- Swing and AWT
- Maven
- NetBeans GUI Builder `.form` files

## Installation

Install JDK 17 and Maven, then run:

```bash
mvn clean compile
```

## Usage

Start the application:

```bash
mvn exec:java
```

Demo credentials:

| Role | Name | Password |
|---|---|---|
| User | `mo` | `1234` |
| Trainer | `trainer` | `trainer123` |
| Admin | `admin` | `admin123` |

New registrations are available immediately during the same application session.

## Project Structure

- `src/main/java/com/mycompany/gymfitnesscenter/` — domain classes and Swing screens
- `pom.xml` — Maven build configuration
- `*.form` — NetBeans GUI Builder metadata stored beside each generated screen

## Future Improvements

- Persist accounts and workout plans in a database or file
- Hash stored passwords before adding persistent authentication
- Complete the trainer profile and schedule screens
- Connect membership, attendance, and payment services to the Swing UI
- Add unit tests for repositories and domain validation

## Known Limitations

- Data is kept in memory and resets when the program exits.
- Several original dashboard screens are placeholders and do not yet expose all domain operations.
