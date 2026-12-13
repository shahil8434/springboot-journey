# Day 09 – Student Management System

A Student Management System built using **Java and Spring Boot** as part of my Spring Boot learning journey.

## 🚀 Project Overview

This project focuses on learning how to build REST APIs using Spring Boot and perform CRUD (Create, Read, Update, Delete) operations with a database.

I am developing this project step by step to understand real-world backend development.

## 🛠️ Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Postman
- IntelliJ IDEA

## 📂 Project Structure

```text
Day-09-CRUD-Operations/
│
├── src/
│   ├── main/
│   │   ├── java/com/example/crudSpringBootDemo/
│   │   │   ├── controller/
│   │   │   │   └── StudentController.java
│   │   │   ├── entity/
│   │   │   │   └── Student.java
│   │   │   ├── repository/
│   │   │   │   └── StudentRepository.java
│   │   │   ├── service/
│   │   │   │   └── StudentService.java
│   │   │   └── CrudSpringBootDemoApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── pom.xml
└── README.md
```

## ✅ Features

- [x] Create Student API
- [ ] Get All Students
- [ ] Get Student By ID
- [ ] Update Student
- [ ] Delete Student
- [ ] MySQL Database Integration
- [ ] Postman API Testing

## 🏗️ Application Architecture

```text
Client (Postman)
      |
      v
Controller Layer
      |
      v
Service Layer
      |
      v
Repository Layer
      |
      v
MySQL Database
```

## ▶️ How to Run

1. Clone this repository.
2. Open the `Day-09-CRUD-Operations` folder in IntelliJ IDEA.
3. Configure your MySQL database connection.
4. Update the database credentials using your local environment variables.
5. Run `CrudSpringBootDemoApplication.java`.
6. Test the REST APIs using Postman.

## 📌 Project Status

🚧 **Work in Progress**

I am continuously improving this project by implementing new CRUD operations and learning Spring Boot concepts.

## 🎯 Learning Objectives

- Understanding REST API development.
- Learning Controller, Service and Repository layers.
- Understanding Spring Data JPA.
- Connecting Spring Boot with MySQL.
- Testing
