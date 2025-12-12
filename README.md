# AI-Generated Spring Boot Application (ChatGPT 5.1)

This repository contains a Spring Boot application generated incrementally using ChatGPT 5.1 as part of a university assignment on generative AI in software development.

The application is built using **Java 17** and **Spring Boot 3**, and models a simple planetary system with planets and moons. Development was carried out through a series of structured prompts, with each prompt resulting in a new commit to demonstrate version control and AI-driven progression.

## Features
- Spring Boot 3 (Java 17)
- Layered architecture (entities, repositories, services, controllers)
- JPA with H2 in-memory database
- REST API with CRUD operations for planets and moons
- DTOs and validation using Jakarta Validation
- Centralised exception handling
- Basic Spring Security with users and roles (USER / ADMIN)
- Sample data for immediate testing

## Running the application
1. Open the project in IntelliJ IDEA.
2. Ensure Java 17 is configured.
3. Run the main Spring Boot application class.
4. The API will be available at `http://localhost:8080`.

The application can be tested using Postman.

## Notes
This project was intentionally generated using AI prompts rather than manual coding. While the application is functional, some design and implementation decisions reflect the limitations and trade-offs of AI-generated code, which are discussed in the accompanying written report.
