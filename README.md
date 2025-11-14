🌐 Spring Boot JWT Todo API

A professional RESTful API built using Spring Boot, Spring Security, JWT Authentication, and MySQL.
This project provides secure user registration/login and a fully protected Todo management system accessible only through valid JWT tokens.

📌 Features
🔐 Authentication

User registration (email + password)
User login with JWT generation
Secure password hashing using BCrypt
Stateless authentication using JWT filter

📝 Todo Management

Create Todo
Update Todo
Delete Todo
Fetch all Todos (per user)
Backend validation

🛡 Security

Custom SecurityConfig
JWT filter for request validation
Role-based access possible
CORS configured for frontend access


| Layer      | Technology            |
| ---------- | --------------------- |
| Backend    | Spring Boot           |
| Security   | Spring Security + JWT |
| Database   | MySQL                 |
| Build Tool | Maven                 |
| ORM        | Hibernate + JPA       |
| Dev Tools  | IntelliJ IDEA         |


📁 Project Structure

src/main/java/firstdemo/firstdemo
│
├── Controller
│   ├── AuthController.java
│   └── TodoController.java
│
├── Service
│   ├── UserService.java
│   └── TodoService.java
│
├── Repository
│   ├── UserRepository.java
│   └── TodoRepository.java
│
├── Utils
│   └── JwtUtil.java
│
├── SecurityConfig.java
├── JwtFilter.java
└── models
├── User.java
└── Todo.java

🔌 API Endpoints

| Method | Endpoint    | Description           |
| ------ | ----------- | --------------------- |
| POST   | `/register` | Register new user     |
| POST   | `/login`    | Login and receive JWT |

Todo

| Method | Endpoint     | Description     |
| ------ | ------------ | --------------- |
| POST   | `/todo`      | Create new todo |
| GET    | `/todo`      | Get all todos   |
| PUT    | `/todo/{id}` | Update todo     |
| DELETE | `/todo/{id}` | Delete todo     |

🔧 Setup Instructions

1️⃣ Clone the Repo

git clone https://github.com/EswarLeon/springboot-jwt-todo-api.git
cd springboot-jwt-todo-api

2️⃣ Configure DB in application.properties

spring.datasource.url=jdbc:mysql://localhost:3306/Todo?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=root
spring.jpa.hibernate.ddl-auto=update

3️⃣ Run the App

Using Maven:

mvn spring-boot:run

Or from IntelliJ:
✔ Run → FirstdemoApplication

🔐 How JWT Works in This Project :

User logs in using email + password
Backend validates credentials
JWT is generated using JwtUtil
Token is added to Authorization: Bearer <token> header
JwtFilter validates token for every protected request
Access granted only if token is valid

📬 Contact
For queries or collaboration, reach out anytime!
