# Blog Management REST API

A comprehensive RESTful API for managing blog posts, categories, and comments built using **Spring Boot 3.x**.  
This project demonstrates REST API design, Spring Data JPA, validation, exception handling, pagination, and Swagger documentation.

---

## 🚀 Tech Stack

- Java 17
- Spring Boot 3.x
- Spring Web
- Spring Data JPA (Hibernate)
- H2 Database (In-Memory)
- Validation (Jakarta Validation)
- Swagger / OpenAPI 3
- Maven

---

## 📂 Project Structure

week6-spring-blog-api/
│── src/main/java/com/blogapi/
│ ├── controller/
│ ├── service/
│ ├── repository/
│ ├── model/
│ │ ├── entity/
│ │ └── dto/
│ ├── exception/
│ └── config/
│
│── src/main/resources/
│ ├── application.properties
│ ├── application-dev.properties
│ └── application-prod.properties
│
│── docs/
│ └── postman_collection.json
│
│── pom.xml
│── README.md

---

## 🔗 API Endpoints

### Posts
- `GET    /api/posts`
- `GET    /api/posts/{id}`
- `POST   /api/posts`
- `PUT    /api/posts/{id}`
- `DELETE /api/posts/{id}`
- `GET    /api/posts/category/{categoryId}`

### Categories
- `GET  /api/categories`
- `POST /api/categories`

### Comments
- `GET  /api/posts/{postId}/comments`
- `POST /api/posts/{postId}/comments`

---

## 🧪 Testing Tools

- **Swagger UI**  
  http://localhost:8080/swagger-ui/index.html

- **H2 Database Console**  
  http://localhost:8080/h2-console  
  - JDBC URL: `jdbc:h2:mem:testdb`
  - Username: `sa`
  - Password: *(empty)*

---

## ▶️ How to Run the Project

```bash
mvn clean install
mvn spring-boot:run
Application will start on:
http://localhost:8080
📦 Sample JSON (Create Post)
{
  "title": "My First Blog Post",
  "content": "This is my first post using Spring Boot",
  "author": "John Doe",
  "categoryId": 1
}
👨‍🎓 Academic Purpose
This project is developed as part of Week 6 – Spring Boot Fundamentals
and demonstrates real-world backend development practices.
✅ Status
✔ Fully Functional
✔ CRUD Operations
✔ Pagination & Sorting
✔ Validation & Exception Handling
✔ Swagger Documentation