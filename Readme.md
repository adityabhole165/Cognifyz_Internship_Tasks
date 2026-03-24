# Java Task Portfolio

A collection of four Java programming projects, each built around a core design principle. From game logic to layered architecture, these projects demonstrate progressively more complex software design patterns.

---

## Projects Overview

| # | Project | Key Concept |
|---|---------|-------------|
| 1 | High or Low Card Guessing Game | System design & game logic flow |
| 2 | Number Pyramid Pattern Generator | Nested loops & JUnit 5 testing |
| 3 | CRUD Task Manager | 3-layer Maven architecture |
| 4 | Temperature Converter | Service layer & unit testing |

---

## Task 1 — High or Low Card Guessing Game

A card guessing game where the player predicts whether the next drawn card will be higher or lower than the current one.

### Structure

```
src/
├── test/
│   └── CardGameRunner.java      # Entry point — creates CardGame and runs the play loop
└── main/
    └── CardGame.java            # All game logic
```

### Key Methods in `CardGame.java`

- `playGame()` — main game loop
- `drawCard()` — draws a random card using `java.util.Random`
- `getPlayerGuess()` — reads and validates H/L input via `Scanner`
- `askPlayAgain()` — handles replay logic
- `printWelcome()` — displays rules
- `printFinalScore()` — shows score and rank

### Game Flow

```
Welcome Screen → Draw Card → Player Guesses H or L → Draw Again
→ Correct: score++ → loop continues
→ Wrong: game over → show final score & rank
→ Tie: card re-drawn automatically
```

### Design Highlights

- Game type identified by the class name and a comment in `CardGameRunner`
- A single `if / else if / else` block handles all outcomes: correct, wrong, or tie
- Input validation in `getPlayerGuess()` rejects anything other than H or L
- `CardGameRunner` acts as the test executor

---

## Task 2 — Number Pyramid Pattern Generator

Generates a number pyramid pattern of configurable size using nested loops.

### Structure

```
src/
├── NumberPyramid.java       # Core pattern logic
├── Main.java                # Entry point
└── NumberPyramidTest.java   # 10 JUnit 5 tests
```

### How the Loops Work

Three nested loops inside `NumberPyramid`:

1. **Outer loop** — runs from `1` to `rows`; controls each row and sets `i` as the row number
2. **Inner loop 1** — prints leading spaces to create the pyramid alignment
3. **Inner loop 2** — prints the row number `i`, repeated `i` times, with spaces between

Changing the `rows` value scales the pyramid perfectly.

### Testing

10 JUnit 5 tests covering row count, digit correctness, edge cases, and exception handling.

---

## Task 3 — CRUD Task Manager *(Cognifyz)*

A full-featured task manager implementing create, read, update, delete, and filter operations across a clean three-layer architecture.

### Architecture

```
Presentation Layer
  └── ConsoleUI.java            # Scanner input, menu rendering, task table display

Business Logic Layer
  └── TaskService.java          # CRUD + filter operations, title validation, business rules
  └── TaskRepository.java       # Interface (decouples service from data layer)

Data Layer
  └── InMemoryTaskRepository.java   # ArrayList-backed storage
  └── Task.java                     # Model: id, title, description, Priority enum, Status enum
                                    # IDs auto-generated via AtomicInteger
```

### Test Layer

Three test classes using JUnit 5 + Mockito:

- `TaskModelTest` — construction, setter validation, enum parsing
- `RepositoryTest` — CRUD operations, filter and count tests, defensive copy checks
- `TaskServiceTest` — mocked repository, business rule enforcement, partial update logic

> The repository interface allows the service layer to be tested in complete isolation — it never knows it's talking to a mock.

---

## Task 4 — Temperature Converter

Converts between Celsius, Fahrenheit, and Kelvin across all six possible directions, with strict separation of concerns between UI and logic.

### Structure

```
src/
├── TemperatureConverterApp.java   # Presentation layer — menu, keyboard input, result display
├── TemperatureConverter.java      # Service layer — all 6 conversion formulas, input validation
├── ConversionDirection.java       # Enum of 6 conversion directions
└── ConversionResult.java          # Immutable result object returned by the service
```

### Supported Conversions

- Celsius → Fahrenheit / Kelvin
- Fahrenheit → Celsius / Kelvin
- Kelvin → Celsius / Fahrenheit

### Validation — Absolute Zero Limits

| Scale | Minimum Allowed Value |
|-------|-----------------------|
| Celsius | ≥ −273.15 |
| Fahrenheit | ≥ −459.67 |
| Kelvin | > 0 |

Values below these limits throw an `IllegalArgumentException`.

### Testing

27 JUnit 5 tests across two classes:

- `TemperatureConverterTest` — all 6 conversion formulas + validation
- `ConversionResultTest` — immutable result object behaviour

No UI dependencies in any test — pure unit testing of the logic layer.

---

## Key Learnings

One theme ran through all four projects: **separation of concerns**.

- Keep game logic out of the runner
- Keep UI out of the service layer
- Keep tests away from production code

These design decisions are what make code maintainable at scale.

---

## Tech Stack

- **Language:** Java
- **Testing:** JUnit 5, Mockito
- **Build Tool:** Maven
- **Architecture Patterns:** Layered architecture, Repository pattern, Dependency injection via interfaces

---

## Getting Started

Each project is self-contained. Clone the repository and navigate to the relevant project folder.

```bash
# Run tests (from the project root)
mvn test

# Compile and run
mvn compile exec:java
```

> Refer to each project's subfolder for specific run instructions.