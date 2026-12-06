# CS 4376 - Library Management System

## Project Overview

This project is a partial implementation of a Library Management System for CS 4376 Software Engineering.

The implementation follows our initial object design, operation contracts, and GRASP principles.

## Implemented Features

- Search library catalog
- Borrow library items
- Return library items
- Reserve unavailable items
- Check member eligibility
- Calculate due dates and late fees
- Handle invalid requests

## GRASP Design Principles

- Controller: LibraryController coordinates system operations.
- Creator: Member creates borrowing transactions, and Item creates reservations.
- Information Expert: Each class manages its own information.
- Low Coupling: Responsibilities are delegated to appropriate classes.
- High Cohesion: Each class has a specific responsibility.

## How to Run

Java 17 or later is recommended.

Compile:
    javac -d out src/*.java

Execute:
    java -cp out Main

## Testing Results

The program was successfully compiled and executed using GitHub Actions.

All eight demonstration scenarios produced the expected output:

1. Search catalog
2. Borrow item
3. Borrow unavailable item
4. Reserve item
5. Return item
6. Borrow reserved item
7. Invalid member
8. Invalid return

## Implementation Assumptions

- Maximum of five active loans per member.
- Borrowing period of 14 days.
- Late fee of $0.50 per overdue day.

## Limitations

The implementation uses in-memory storage.
Database integration, a graphical user interface, and complete membership registration are outside the current scope.

The demonstration uses printed results rather than automated assertions. Overdue fees and complex reservation scenarios require additional testing.

## AI Usage Disclosure

ChatGPT was used to generate and explain the Java implementation and assist with documentation. The implementation was uploaded and executed using GitHub Actions.
