# Day-08: Spring Boot Application Properties

## Overview
Today, I learned how to manage application configuration using `application.properties` in Spring Boot.

Instead of hardcoding configuration values in Java classes, I used externalized configuration to make the application more flexible and maintainable.

## Concepts Learned

- Application Properties
- Externalized Configuration
- `@ConfigurationProperties`
- Constructor-based Dependency Injection
- `ApplicationRunner`
- Spring Beans using `@Component`
- Reading custom configuration values
- Mapping properties to Java objects

## Project Structure

```text
Day-08/
├── DemoApplication.java
├── DemoRunner.java
├── PaymentGateway.java
├── PaymentProperties.java
├── application.properties
└── README.md
```

## 1. Application Properties

File: `application.properties`

```properties
spring.application.name=demo

payment-property.type=patym
payment-property.retry-count=10
payment-property.enabled=true
payment-property.time-out=3000
```

## 2. PaymentProperties

Used `@ConfigurationProperties` to bind configuration values from `application.properties` to Java class fields.

## 3. PaymentGateway

Used constructor-based dependency injection to access `PaymentProperties`.

Created getter methods to retrieve:
- Payment type
- Retry count
- Enabled status
- Timeout

## 4. DemoRunner

Implemented `ApplicationRunner` to execute the `print()` method automatically after the Spring application starts.

## Expected Console Output

```text
patym
3000
true
10
```

## Key Takeaway

I learned how Spring Boot automatically maps external configuration properties to Java objects using `@ConfigurationProperties`.

This approach helps avoid hardcoding values and makes applications easier to configure and maintain.

---

**Day-08 Completed!**

Continuously learning and building my Java Backend Development skills.

#Java #SpringBoot #BackendDevelopment #LearningJourney #100DaysOfCode
