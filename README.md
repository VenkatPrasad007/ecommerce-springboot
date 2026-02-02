# Ecommerce Project

## 📖 About
This is a basic **Spring Boot Ecommerce Application**.  
It provides CRUD operations for products and initializes sample data on first run.  
The project is designed as a foundation for future enhancements such as authentication, authorization, and advanced ecommerce features.

---

## ⚙️ Dependencies
The project uses the following key dependencies:

- **Spring Boot Starter Web** – for building REST APIs
- **Spring Boot Starter Data JPA** – for database access using JPA/Hibernate
- **MySQL Connector** – for connecting to MySQL database
- **Spring Boot Starter Test** – for unit and integration testing
- **Swagger / Springdoc OpenAPI** – for API documentation and endpoint testing
- **HikariCP** – for efficient database connection pooling

---

## 🚀 How to Run Locally

### Prerequisites
- Java 17+
- Maven 3+
- MySQL

### Steps
1. Clone the repository:
   ```bash
   git clone https://github.com/VenkatPrasad007/ecommerce-basic.git
   cd ecommerce-basic

---

Configure database in src/main/resources/application.properties:

# important create applications.properties file in src/main/resources folder and add below configurations
spring.application.name=ecommerce
#database Configuration
spring.jpa.defer-datasource-initialization=true
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce
spring.datasource.username=yourdbusername 
spring.datasource.password=yourdbpassword
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.sql.init.mode=always
server.servlet.context-path=/ecommerce

---

### Build and run the project:
bash
mvn clean install
mvn spring-boot:run
Access the application:

API base URL: http://localhost:8080/ecommerce

Swagger UI: http://localhost:8080/ecommerce/swagger-ui/index.html

📑 Swagger Documentation
Swagger is integrated to explore and test endpoints easily.

Swagger UI:
Navigate to http://localhost:8080/ecommerce/swagger-ui/index.html (localhost in Bing) after starting the application.

You will see all available endpoints (e.g., /products, /products/{id}).

You can test CRUD operations directly from the Swagger interface.

🛠️ Features
Product CRUD operations (Create, Read, Update, Delete)

Initial sample data loading via data.sql

RESTful API endpoints documented with Swagger

Ready for extension with security, authentication, and advanced ecommerce features