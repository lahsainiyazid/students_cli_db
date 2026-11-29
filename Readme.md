# Student Management System — Java & JDBC

A command-line student management application built with Java, JDBC and SQLite. The application provides persistent student data storage and supports complete CRUD operations through an interactive terminal interface.

## Features

- Display all registered students.
- Retrieve a student by ID.
- Register new students.
- Update student information.
- Delete students.
- Import student records from a CSV file.
- Automatically generate student IDs.
- Enforce database constraints.
- Handle SQL exceptions.
- Use parameterized queries to prevent SQL injection.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java | Application logic |
| JDBC | Database connectivity |
| SQLite | Persistent data storage |
| SQL | Database operations |
| Git | Version control |

## Project Structure

```text
db_students/
├── Main.java
├── db/
│   └── DbConnection.java
├── model/
│   └── Student.java
├── repository/
│   └── StudentRepository.java
├── data/
│   └── students.csv
├── lib/
│   └── JDBC dependencies
├── .gitignore
└── README.md
```

## Database Schema

```sql
CREATE TABLE IF NOT EXISTS students (
    student_id INTEGER PRIMARY KEY,
    name TEXT NOT NULL,
    last_name TEXT NOT NULL,
    city TEXT NOT NULL,
    age INTEGER NOT NULL CHECK (age > 0),
    grade REAL NOT NULL CHECK (grade BETWEEN 0 AND 20)
);
```

## Installation and Execution

### 1. Prerequisites

- Java JDK 17 or later
- Git
- SQLite JDBC driver

### 2. Clone the repository

```bash
git clone https://github.com/lahsainiyazid/java_students_cli.git
cd java_students_cli
```

### 3. Install JDBC dependencies

Download the SQLite JDBC dependencies from the official repository:

https://github.com/xerial/sqlite-jdbc/releases

For Linux, using version 3.54.1.0:

```bash
mkdir -p lib

wget -P lib/ https://github.com/xerial/sqlite-jdbc/releases/download/3.54.1.0/sqlite-jdbc-3.54.1.0-without-natives.jar

wget -P lib/ https://github.com/xerial/sqlite-jdbc/releases/download/3.54.1.0/sqlite-jdbc-3.54.1.0-natives-linux.jar
```

### 4. Compile the application

```bash
javac -cp ".:lib/*" -d out Main.java db/*.java model/*.java repository/*.java
```

### 5. Run the application

```bash
java -cp "out:lib/*" Main.Main
```

## Application Menu

```text
Welcome to your CLI student management system!

1   - Display all students
2   - Find a student by ID
3   - Update name
4   - Update last name
5   - Update city
6   - Update age
7   - Update grade
8   - Insert student
9   - Delete student
100 - Exit
```

## Engineering Concepts

This project demonstrates practical implementation of:

- Object-oriented programming.
- Relational database design.
- CRUD operations.
- JDBC database connectivity.
- Prepared statements and parameter binding.
- ResultSet navigation.
- Exception handling.
- Automatic resource management using try-with-resources.
- CSV file processing.
- Database constraint enforcement.

## Project Objective

The objective of this project is to develop a practical understanding of Java backend development and database interaction without relying on external application frameworks.

It serves as a foundation for more advanced backend applications using Maven, PostgreSQL and Spring Boot. 
