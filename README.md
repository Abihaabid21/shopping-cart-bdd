# Part A: Shopping Cart BDD (Cucumber + JUnit 5)

Automated Behavior-Driven Development (BDD) test suite for a shopping cart using Java 21, Maven, Cucumber 7.20.1, JUnit 5, and PicoContainer.

## Setup
- Java 21 (JDK)
- Maven 3.9.x (added to Windows `PATH`)

## Features Covered
- **Task 1:** Adding/removing items, quantity updates, subtotal calculation, shipping rules ($5 under $50, free at $50+), and negative tests (quantity 0, max 10 items, removed item absence).
- **Task 2:**
  - `Background` for an empty cart
  - `Scenario Outline` (discount codes `SAVE10`, `SAVE20`, `NONE` and shipping boundaries)
  - `DataTable` (`asMaps()`) for adding mixed items
  - Custom `@ParameterType` for money values (e.g., `$12.50`)
  - Lifecycle `Hooks` (`@Before`, `@After`, `@AfterStep`)
  - Tag filtering (`@smoke`, `@regression`, `@negative`) with defaults in `junit-platform.properties`
  - Shared state and expected exception checks via `cucumber-picocontainer` and `World`
  - HTML and JSON reporting

## How to Run (PowerShell)
- Run full suite:
  ```powershell
  mvn test