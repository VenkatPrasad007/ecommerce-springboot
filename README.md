# E-commerce Spring Boot Project

A lightweight Spring Boot e-commerce application focused on product management. The project demonstrates a clean MVC-style backend using Spring Boot, JPA, and MySQL for managing product records with basic CRUD operations.

## Overview

This project was built to practice backend development with Spring Boot and database integration. It supports:
- product creation
- product listing
- product lookup by ID
- product update
- product deletion
- sample product seed data

The application is intentionally simple and structured to serve as a foundation for a larger e-commerce system.

## Features

- Product CRUD operations
- Spring Boot REST controller layer
- JPA entity model and repository layer
- MySQL integration
- Seed data initialization through `data.sql`
- Swagger/OpenAPI support for API documentation
- Product validation checks for null values

## Tech Stack

- Java 17
- Spring Boot 4.0.2
- Spring Web MVC
- Spring Data JPA
- MySQL
- Maven
- Springdoc OpenAPI

## Project Structure

```text
src/
├── main/
│   ├── java/com/ecommerce/
│   │   ├── EcommerceApplication.java
│   │   ├── controller/
│   │   │   └── MainController.java
│   │   ├── customexception/
│   │   │   └── NullProductException.java
│   │   ├── model/
│   │   │   └── Product.java
│   │   ├── repository/
│   │   │   └── ProductRepository.java
│   │   └── service/
│   │       └── ProductService.java
│   └── resources/
│       ├── data.sql
│       └── application.properties
└── test/java/com/ecommerce/
    └── EcommerceApplicationTests.java
```

## Current Implemented Functionality

The project currently includes the following backend endpoints:

| Method | Endpoint | Purpose |
|--------|----------|---------|
| GET | `/products` | Fetch all products |
| GET | `/product/{id}` | Fetch product by ID |
| POST | `/product` | Create a new product |
| PUT | `/product` | Update an existing product |
| DELETE | `/product` | Delete a product |

Product fields include:
- `productId`
- `productName`
- `category`
- `productPrice`
- `imageLink`
- `productColor`

## Database Configuration

Configure MySQL in `application.properties` or the equivalent config file:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce
spring.datasource.username=your_db_username
spring.datasource.password=your_db_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.sql.init.mode=always
server.servlet.context-path=/ecommerce
```

## Getting Started

### Prerequisites

- Java 17+
- Maven 3+
- MySQL Server

### Clone and Run

```bash
git clone https://github.com/VenkatPrasad007/ecommerce-springboot.git
cd ecommerce-springboot
./mvnw clean install
./mvnw spring-boot:run
```

### Access the application

- API base: `http://localhost:8080/ecommerce`
- Swagger UI: `http://localhost:8080/ecommerce/swagger-ui/index.html`

## Sample Data

The project uses `src/main/resources/data.sql` to insert sample products when the application starts.

## Notes

This project is a beginner-to-intermediate backend project and is suitable as a learning example for:
- Spring Boot application structure
- JPA entity modeling
- repository/service/controller layering
- RESTful CRUD patterns
- database seeding

## License

This project is intended for educational and portfolio purposes.
