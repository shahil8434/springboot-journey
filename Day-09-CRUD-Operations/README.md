# Day 09 – Student Management System (CRUD Operations)

## 📌 Project Overview

This project is part of my Spring Boot learning journey. I am building a Student Management System using Spring Boot and Java to understand how REST APIs work and how different application layers communicate with each other.

## 🛠️ Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Spring Web
- MySQL
- Maven
- IntelliJ IDEA
- Git & GitHub

## 📂 Project Structure

```text
src/main/java/com/example/crudSpringBootDemo/
│
├── controller/
│   └── StudentController.java
│
├── entity/
│   └── Student.java
│
├── repository/
│   └── StudentRepository.java
│
├── service/
│   └── StudentService.java
│
└── CrudSpringBootDemoApplication.java
```

## 🏗️ Application Architecture

The project follows a layered architecture:

1. **Controller Layer:** Handles incoming HTTP requests.
2. **Service Layer:** Contains business logic.
3. **Repository Layer:** Communicates with the database.
4. **Entity Layer:** Represents the Student database table.

## 🗄️ Database

- Database: MySQL
- ORM: Spring Data JPA / Hibernate
- Database connection configured through `application.properties`.

## 🎯 Learning Objectives

- Understanding Spring Boot project structure.
- Creating REST APIs.
- Understanding `@RestController` and `@RequestBody`.
- Implementing Controller, Service and Repository layers.
- Connecting Spring Boot with MySQL.
- Understanding JPA and Hibernate.
- Practising Git and GitHub version control.

## 🚀 Future Improvements

- Complete Create, Read, Update and Delete operations.
- Test REST APIs using Postman.
- Improve exception handling.
- Add validation.
- Improve project documentation.

## 👨‍💻 Author

**Shahil Kumar**

B.Tech Computer Science & Engineering

GitHub: [shahil8434](https://github.com/shahil8434)

---

*Part of my Spring Boot Learning Journey – Day 09.*
