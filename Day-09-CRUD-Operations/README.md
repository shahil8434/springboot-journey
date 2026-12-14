# Day 09 – Student CRUD Operations | Spring Boot

A beginner-friendly Student Management System built using **Java and Spring Boot**. This project demonstrates how to perform CRUD (Create, Read, Update, Delete) operations using Spring Data JPA and a MySQL database.

## 🚀 Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- IntelliJ IDEA
- MySQL Workbench

## 📌 Features

- Create a new student record.
- Retrieve student details by ID.
- Retrieve all student records.
- Update existing student details.
- Delete a student record.
- Connect Spring Boot with a MySQL database.
- Use Spring Data JPA repositories for database operations.

## 🏗️ Project Structure

```text
Day-09-CRUD-Operations
│
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com.example.crudSpringBootDemo
│   │   │       ├── controller
│   │   │       │   └── StudentController.java
│   │   │       ├── service
│   │   │       │   └── StudentService.java
│   │   │       ├── repository
│   │   │       │   └── StudentRepository.java
│   │   │       ├── entity
│   │   │       │   └── Student.java
│   │   │       └── CrudSpringBootDemoApplication.java
│   │   │
│   │   └── resources
│   │       └── application.properties
│   │
│   └── test
│
├── pom.xml
└── README.md
```

## 🗄️ Database Configuration

This project uses MySQL as its database.

Create a database in MySQL Workbench:

```sql
CREATE DATABASE student_crud_db;
```

Configure `application.properties`:

```properties
spring.application.name=crudSpringBootDemo

spring.datasource.url=jdbc:mysql://localhost:3306/student_crud_db
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

**Important:** Set `DB_PASSWORD` as an environment variable in your IntelliJ Run Configuration. Never upload your actual database password to GitHub.

## ⚙️ How to Run the Project

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Create the MySQL database `student_crud_db`.
4. Configure your `DB_PASSWORD` environment variable.
5. Make sure MySQL Server is running.
6. Run the Spring Boot application.

The application will start at:

```text
