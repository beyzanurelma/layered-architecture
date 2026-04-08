# LAB REPORT - Layered Architecture

## 1. What is Layered Architecture?
Layered architecture separates the application into layers based on responsibilities.

## 2. Layers in this project
- Presentation: Handles user requests
- Business: Contains logic
- Persistence: Handles data

## 3. Dependency Injection
Dependencies are passed via constructors manually.

## 4. Strict Layering
Each layer only communicates with the layer directly below it.