# 🧑‍🎓 Student Management REST API

A simple **Student Management System** built using **Spring Boot 3**, **Spring Data JPA**, and **H2 Database**.  
It provides CRUD operations, pagination, sorting, search, validation, and is containerized using **Docker**.

---

## 🚀 Features

- Create, Read, Update, and Delete (CRUD) student records  
- Pagination and sorting support for listing students  
- Search students by name or course  
- Field validation (email format, not null, age > 18)  
- Global exception handling with proper HTTP response codes  
- Interactive API documentation with Swagger UI  
- Containerized using Docker  

---

## 🛠️ Technologies Used

- **Java 21**
- **Spring Boot 3**
- **Spring Data JPA**
- **H2 Database** (in-memory)
- **Hibernate Validator**
- **Springdoc OpenAPI (Swagger UI)**
- **Docker**

---

## ⚙️ Project Setup (Local Run)


### 1️⃣ Clone the Repository

git clone https://github.com/Sivananthini164/student-management.git

cd student-management


2️⃣ Build the Project

mvn clean install


3️⃣ Run the Application

mvn spring-boot:run

The app will start at:

http://localhost:8080


🐳 Run with Docker


1️⃣ Build the JAR file

mvn clean package -DskipTests

2️⃣ Build Docker Image

docker build -t student-management-app .

3️⃣ Run Docker Container

docker run -d -p 8080:8080 --name student-container student-management-app

4️⃣ Access the Application

Swagger UI → http://localhost:8080/swagger-ui.html

H2 Console → http://localhost:8080/h2-console


🧩 API Endpoints

Method	Endpoint	Description

POST	/api/students	Create a new student

GET	/api/students/{id}	Get student by ID

GET	/api/students	Get all students (with pagination & sorting)

PUT	/api/students/{id}	Update student by ID

DELETE	/api/students/{id}	Delete student by ID

GET	/api/students/search?keyword={keyword}	Search students by name or course


📄 Pagination & Sorting Example

GET /api/students?page=0&size=3&sortBy=name

Response Example


{

  "content": [
  
    {
    
      "id": 1,
      
      "name": "Ravi",
      
      "email": "ravi@example.com",
      
      "course": "Java",
      
      "age": 22
      
    }
    
  ],
  
  "pageable": true,
  
  "totalElements": 10
  
}


🔍 Validation Rules

Field	Rule

name	Cannot be blank

email	Must be a valid email format

course	Cannot be blank

age	Must be greater than or equal to 18


⚠️ Exception Handling

All exceptions are handled globally in GlobalExceptionHandler.java, returning proper HTTP codes like:

400 BAD_REQUEST for validation errors

404 NOT_FOUND for missing records

500 INTERNAL_SERVER_ERROR for unexpected issues


📘 Example Request

POST /api/students

{

  "name": "Ravichandran",
  
  "email": "ravi@gmail.com",
  
  "course": "Spring Boot",
  
  "age": 23
  
}

Response (201 Created)


{

  "id": 1,
  
  "name": "Ravichandran",
  
  "email": "ravi@gmail.com",
  
  "course": "Spring Boot",
  
  "age": 23
  
}


🧠 Author

R. Sivananthini - ICT21927
