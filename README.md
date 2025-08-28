# Spring Boot REST API - CRUD Example  

This project demonstrates a REST API built with **Spring Boot**, **Spring Data JPA**, and **MySQL**.  
It covers complete **CRUD (Create, Read, Update, Delete)** operations along with proper **HTTP status handling** and **global exception management**.  

---

## 🚀 Features
- ✅ RESTful API Endpoints  
- ✅ CRUD Operations using Spring Data JPA  
- ✅ MySQL Database Integration  
- ✅ Exception Handling with `@ControllerAdvice`  
- ✅ Returns Proper HTTP Status Codes (`200 OK`, `201 Created`, `404 Not Found`, etc.)  

---

## 🛠️ Tech Stack
- Java 17+  
- Spring Boot  
- Spring Data JPA / Hibernate  
- MySQL  
- Maven  

---

## 📌 API Endpoints

### Products API
| Method | Endpoint             | Description            |
|--------|----------------------|------------------------|
| POST   | `/api/products`      | Create new product     |
| GET    | `/api/products`      | Get all products       |
| GET    | `/api/products/{id}` | Get product by ID      |
| PUT    | `/api/products/{id}` | Update product by ID   |
| DELETE | `/api/products/{id}` | Delete product by ID   |

---

## ⚙️ Setup & Run Locally

1. **Clone the repository**
   ```bash
git clone https://github.com/atul-rajput123/springboot-crud-restapi.git
   cd springboot-crud-restapi

Configure MySQL in application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/restapi
spring.datasource.username=
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect

Run the project
mvn spring-boot:run

🎯 Testing the API

Use Postman or cURL:
Create Product:

POST /api/products
{
  "name": "Laptop",
  "price": 55000,
  "description": "Dell Inspiron"
}

👨‍💻 Author
Atul Rajput

   git clone https://github.com/atul-rajput123/springboot-crud-restapi.git
   cd springboot-crud-restapi
