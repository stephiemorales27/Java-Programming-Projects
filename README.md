# Java-Programming-Projects
# Java Programming Projects
 
**The problem:** a program that forgets everything when it closes, or that cannot be extended without being rewritten, is not much use. These projects solve three everyday programming problems in Java: managing files, keeping data between runs, and organizing code so new features fit in easily.
 
> **Note on attribution.** These projects were completed as structured coursework exercises, built from instructor-provided templates with guided implementation steps (TODOs). My contribution is implementing the required logic, applying Java concepts correctly, testing the resulting behavior, and documenting the code. This repository is a record of applied learning in Java fundamentals and object-oriented programming, not production software.
 
## The problems, and how each project solves one
 
### 1. "How do I work with files and keep data between runs?"
**`MyBooksManagementSystem`**: a file and directory manager for a book collection.
- Lists, creates, renames, copies and deletes files and directories with `java.io.File` and `java.nio.file.Files`.
- Saves `Book` objects to binary files and loads them back with `ObjectOutputStream` / `ObjectInputStream` (object serialization), so data survives after the program closes.
- Handles failures with try-with-resources, `IOException` and `ClassNotFoundException` so a missing or damaged file does not crash the program.
 
### 2. "How do I find, sort and track information in a library?"
**`search-engine`**: a console library catalog.
- Loads books from a text file (title, author, year) and lets the user view all books or search by keyword.
- Sorts the catalog with sorting algorithms written from scratch: bubble sort, insertion sort and quicksort, each taking a `Comparator` so the same code can sort by title, author or year.
- Saves the library with serialization and loads it on the next start, falling back to the text file when no saved copy exists.
- Records each search, sort and view in a log file (`UserInteractionLogger`).
- Interactive menu built with `Scanner`.
 
### 3. "How do I organize code so new features fit in?"
**`ZooManagementSystem`**: a console zoo application.
- An abstract `Animal` superclass with `Tiger`, `Dolphin` and `Penguin` subclasses, so shared behavior is written once.
- `Eat`, `Walk` and `Swim` interfaces describe behaviors that only some animals have, so adding a new animal does not mean rewriting existing code.
- Polymorphism lets the program treat every animal the same way while each one behaves its own way.
- Interactive, menu-driven interface using `Scanner`.
 
## Skills demonstrated
 
| Area | Details |
|---|---|
| File handling | `java.io`, `java.nio.file`, text files, directories, logging to a file |
| Data persistence | Object serialization with `ObjectOutputStream` / `ObjectInputStream` |
| Algorithms | Bubble sort, insertion sort, quicksort, keyword search, `Comparator` |
| Object-oriented design | Abstraction, inheritance, interfaces, polymorphism |
| Reliability | Exception handling, try-with-resources |
 
## Technologies
 
Java · Java I/O (`java.io`, `java.nio.file`) · Object Serialization · Object-Oriented Programming
 
## Author
 
Stephanie Morales Villalobos · [LinkedIn](https://www.linkedin.com/in/smoralesvillalobos) · [GitHub](https://github.com/stephiemorales27)

