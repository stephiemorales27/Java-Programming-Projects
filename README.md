# Java-Programming-Projects
A collection of Java applications developed as part of a "Programming with Java" course, focused on core object-oriented programming concepts, file I/O, and object serialization.

## Overview

This repository contains two Java case studies completed as coursework exercises. Together, they demonstrate foundational and intermediate Java concepts: file and directory management, object serialization, exception handling, and object-oriented design principles (inheritance, interfaces, and polymorphism).

## Note on Code Attribution

These projects were completed as structured coursework exercises, built from instructor-provided templates with guided implementation steps (TODOs). My contribution consists of implementing the required logic, applying Java concepts correctly, testing the resulting behavior, and documenting the code. This repository is shared as a record of applied learning in Java fundamentals and object-oriented programming, not as original tooling or production software.

## Technologies
Java

Java I/O (java.io, java.nio.file)

Object Serialization (ObjectOutputStream / ObjectInputStream)

Object-Oriented Programming (Abstraction, Inheritance, Interfaces, Polymorphism)

## Contents

## MyBooksManagementSystem

A file and directory management application that:

Lists, creates, renames, copies, and deletes files and directories using the java.io.File and java.nio.file.Files APIs.
Serializes and deserializes Book objects to and from binary files using ObjectOutputStream / ObjectInputStream.
Applies exception handling (try-with-resources, IOException, ClassNotFoundException) for robust file operations.

## ZooManagementSystem

A console-based, object-oriented Zoo application that:

Uses an abstract Animal superclass with Tiger, Dolphin, and Penguin subclasses to demonstrate inheritance and polymorphism.
Implements the Eat, Walk, and Swim interfaces to model shared and species-specific animal behaviors.
Provides an interactive, menu-driven console interface using Java's Scanner class for user input and property management.
