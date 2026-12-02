# Student Grade Calculator

A beginner-friendly Java Swing desktop application for entering student details and five subject marks, then calculating the total, average, percentage, grade, and pass/fail result.

## Features

- Student name, register number, department, and semester fields
- Five subject marks, each out of 100
- Total marks out of 500, average, percentage, and final grade
- PASS only when every subject mark is at least 40; otherwise FAIL
- Input validation with clear messages for missing or invalid values
- CALCULATE, CLEAR, RESET, and EXIT buttons
- Dark blue and white interface with clear result styling

Grades use the average mark: A+ (90–100), A (80–89), B (70–79), C (60–69), D (50–59), E (40–49), and F (below 40). A student's grade is based on the average even when an individual subject score causes the final result to be FAIL.

## Project files

- `Main.java` — application entry point
- `Student.java` — student details and marks
- `GradeCalculator.java` — calculation and grade rules
- `GradeCalculatorUI.java` — Swing interface and input validation

## Run in VS Code

1. Install a JDK (Java 8 or newer) and the **Extension Pack for Java** in VS Code.
2. Open this project folder in VS Code.
3. Open `Main.java` and select **Run Java** (or **Run** above the `main` method).

Alternatively, open a terminal in the project folder and run:

```text
javac Main.java Student.java GradeCalculator.java GradeCalculatorUI.java
java Main
```

The application opens in a desktop window; a graphical desktop session is required.

## Example

For marks 95, 85, 75, 90, and 80, the calculator shows total **425 / 500**, average **85**, percentage **85%**, grade **A**, and result **PASS**.
