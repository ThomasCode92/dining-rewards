# AGENT Instructions

Dining Rewards is a plain Spring Framework (not Spring Boot) sample app for
the [Spring Framework Essentials](https://spring.academy/courses/spring-framework-essentials)
course.

## Tech Stack

- [Spring Framework 7](https://spring.io/projects/spring-framework#overview)
- Java 25, managed with [sdkman](https://sdkman.io/)
- Build and dependency management with [Gradle](https://gradle.org/)

## Commands

- Build: `./gradlew build`
- Test: `./gradlew test`
- Format: `./gradlew spotlessApply`
- Clean, Format, and Build: `./gradlew clean spotlessApply build`

## Rules

- Use core Spring Framework only — no Spring Boot (no starters,
  autoconfiguration, `application.properties`, embedded server).
- Teach and explain; guide the student to write code themselves rather than
  handing over full solutions.
