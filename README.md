# CS 4376 - Library Management System

## Project Overview

This project is a partial implementation of a Library
Management System for CS 4376 Software Engineering.

The implementation follows our initial object design,
operation contracts, and GRASP design principles.

## Implemented Features

- Search library catalog
- Borrow library items
- Return library items
- Reserve unavailable items
- Check member eligibility
- Calculate due dates and late fees
- Handle invalid borrowing and returning requests

## Software Classes

- LibraryController
- MemberRegistry
- Catalog
- Item
- ItemCopy
- Member
- BorrowingTransaction
- Reservation
- Main (demonstration program)

## GRASP Principles

- Controller: LibraryController coordinates operations.
- Creator: Member creates borrowing transactions.
- Creator: Item creates reservations.
- Information Expert: Domain classes manage their own data.
- Low Coupling: Responsibilities are delegated.
- High Cohesion: Each class has a specific responsibility.

## How to Run

Requires Java 17 or later.

```bash
javac -d out src/*.java
java -cp out Main
```

## Testing Results

GitHub Actions successfully compiled and executed
the Java implementation.

All eight demonstration scenarios produced the
expected output.

## Implementation Assumptions

- Maximum of five active loans per member.
- Borrowing period of 14 days.
- Late fee of $0.50 per overdue day.

## Limitations

The system uses in-memory storage instead of a database.
A graphical user interface and complete membership
registration are outside the scope of this implementation.

Overdue fee calculations and complex reservation scenarios
require additional testing. The current demonstration
does not use automated assertions.

## AI Usage Disclosure

ChatGPT was used to generate and explain the Java
implementation and assist with project documentation.
The code was uploaded to GitHub and executed using
GitHub Actions.
