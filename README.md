# Student Management CLI - Pure Java Clean Architecture

A foundational Java project built entirely without external frameworks. This application serves as a practical implementation of **Clean Architecture**, **SOLID principles**, and **Manual Dependency Injection**.

## Project Objective

The goal of this project was to understand the core mechanics of software architecture before introducing frameworks like Spring Boot. By manually wiring dependencies and strictly isolating business rules, this project demonstrates a deep understanding of how scalable systems are structured under the hood.

## Architecture Overview

The system is strictly divided into layers, ensuring that the core business logic remains independent of the database or UI.

```text
src/
├── core/                           # Enterprise Business Rules
│   └── Student.java                # Domain Entity (Strictly Encapsulated)
│
├── application/                    # Application Business Rules (Use Cases)
│   ├── RegisterStudentUseCase.java # Single Responsibility Principle in action
│   ├── ListStudentsUseCase.java
│   ├── DeleteStudentUseCase.java
│   ├── UpdateStudentUseCase.java
│   └── StudentRepository.java      # The Contract (Dependency Inversion)
│
├── adapters/                       # Interface Adapters (Conceptual in this version)
│
├── infrastructure/                 # Frameworks & Drivers
│   └── InMemoryStudentRepository.java # Concrete implementation of the repository
│
└── Main.java                       # Composition Root (Manual Dependency Injection)
```

## Key Concepts Applied

* **Encapsulation:** The `Student` entity tightly controls its data (e.g., the enrollment number `n_matricula` has no setter, guaranteeing immutability after creation).
* **Single Responsibility Principle (SRP):** Each Use Case class has exactly one reason to change. The logic for registering a student is completely isolated from the logic for deleting one.
* **Dependency Inversion Principle (DIP):** Use Cases depend solely on the `StudentRepository` interface, completely unaware of the `InMemoryStudentRepository` implementation.
* **Composition Root:** The `Main.java` class acts as the single place in the application where objects are instantiated and dependencies are manually injected (simulating what an IoC container does).
* **Polymorphism & Safe Collections:** Utilizing interfaces to swap implementations and using modern Java features like `removeIf` to avoid `ConcurrentModificationException` during memory operations.

## How to Run

Since this is a pure Java project without dependencies like Maven or Gradle:
1. Clone the repository.
2. Open the project in your IDE.
3. Run the `Main.java` file.
4. The application will execute in the standard terminal/console.

---
**Author:** Nicolas Cleik