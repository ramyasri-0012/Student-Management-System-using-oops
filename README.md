# Java OOP Concepts – Academic Practice Programs

This repository contains Java programs demonstrating **core Object-Oriented Programming (OOP) concepts** such as inheritance, method overriding, interfaces, multiple inheritance using interfaces, polymorphism, and late binding.

These programs are written for **academic learning, lab practice, viva preparation, and interview basics**.


## Topics Covered

### 1. Inheritance & Method Overriding
- Base class: `Student`
- Derived classes:
  - `EngineeringStudent`
  - `MedicalStudent`
- Overriding `calculateGrade()` with different grading logic


### 2. Interfaces & Multiple Inheritance
- Interfaces:
  - `SportsParticipant`
  - `CulturalParticipant`
- Implementing multiple interfaces in a single class
- Understanding how Java supports multiple inheritance using interfaces


### 3. All-Rounder Student (Hybrid Example)
- Class: `AllRounderStudent`
- Extends `Student`
- Implements:
  - `SportsParticipant`
  - `CulturalParticipant`
- Demonstrates:
  - Method overriding
  - Multiple inheritance using interfaces


### 4. Runtime Polymorphism & Late Binding
- Reference of type `Student`
- Assigned objects of:
  - `EngineeringStudent`
  - `MedicalStudent`
  - `AllRounderStudent`
- Method called:
  - `calculateGrade()`
- Shows how JVM resolves method calls at runtime


### 5. Interface Reference & Runtime Polymorphism
- Reference of type `SportsParticipant`
- Assigned object of `AllRounderStudent`
- Method called:
  - `playSport()`
- Demonstrates polymorphism using interface references


 🛠️ Technologies Used
- Language: **Java**
- Concepts:
- OOP
- Inheritance
- Interfaces
- Polymorphism
- Method Overriding
- Dynamic Method Dispatch


