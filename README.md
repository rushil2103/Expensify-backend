# Expense Tracker — Backend API

A production-ready RESTful API for a full-stack Expense Tracker application, built with **Spring Boot 3**, **Spring Security**, **JWT Authentication**, and **PostgreSQL**. Designed as a portfolio project demonstrating enterprise-level Java backend development.

---

## 🚀 Tech Stack

| Technology | Version | Purpose |
|---|---|---|
| Java | 17 | Core language |
| Spring Boot | 3.2.4 | Application framework |
| Spring Security | 6.x | Authentication & authorization |
| Spring Data JPA | 3.x | Database ORM |
| JWT (JJWT) | 0.11.5 | Stateless authentication tokens |
| PostgreSQL | 15+ | Primary database |
| Lombok | Latest | Boilerplate reduction |
| Maven | 3.9+ | Build & dependency management |

---

## 📁 Project Structure

```
src/
└── main/
    ├── java/com/portfolio/expensetracker/
    │   ├── ExpenseTrackerApplication.java   # Entry point
    │   ├── config/
    │   │   └── SecurityConfig.java          # Spring Security & CORS config
    │   ├── controller/
    │   │   ├── AuthController.java          # Register & login endpoints
    │   │   ├── CategoryController.java      # Category CRUD
    │   │   ├── TransactionController.java   # Transaction CRUD
    │   │   └── UserController.java          # User profile management
    │   ├── dto/                             # Data Transfer Objects
    │   │   ├── AuthRequest.java
    │   │   ├── AuthResponse.java
    │   │   ├── RegisterRequest.java
    │   │   ├── TransactionDto.java
    │   │   └── UserDto.java
    │   ├── exception/
    │   │   ├── BadRequestException.java
    │   │   └── GlobalExceptionHandler.java  # Centralized error handling
    │   ├── model/
    │   │   ├── Category.java
    │   │   ├── Transaction.java
    │   │   └── User.java
    │   ├── repository/
    │   │   ├── CategoryRepository.java
    │   │   ├── TransactionRepository.java
    │   │   └── UserRepository.java
    │   ├── security/
    │   │   ├── JwtAuthFilter.java           # JWT request filter
    │   │   └── JwtUtil.java                 # Token generation & validation
    │   └── service/
    │       ├── AuthService.java
    │       ├── CategoryService.java
    │       ├── TransactionService.java
    │       └── UserService.java
    └── resources/
        └── application.properties           # App configuration
```

---

## ⚙️ Prerequisites

Make sure you have the following installed:

- [JDK 17+](https://adoptium.net/)
- [Apache Maven 3.9+](https://maven.apache.org/)
- [PostgreSQL 15+](https://www.postgresql.org/) (or a hosted instance like [Neon](https://neon.tech))

---

## 🛠️ Setup & Installation

### 1. Clone the Repository

```bash
git clone https://github.com/your-username/expense-tracker.git
cd expense-tracker/backend
```

### 2. Configure Environment

Open `src/main/resources/application.properties` and update the database credentials:

```properties
spring.datasource.url=jdbc:postgresql://<HOST>/<DATABASE>?sslmode=require
spring.datasource.username=<YOUR_DB_USERNAME>
spring.datasource.password=<YOUR_DB_PASSWORD>
```

> **Security Note:** For production, use environment variables or a secrets manager instead of hardcoding credentials.

### 3. Run the Application

```bash
mvn spring-boot:run
```

The API server will start on **http://localhost:8080**.

---

## 📡 API Endpoints

### Authentication

| Method | Endpoint | Description | Auth Required |
|---|---|---|---|
| `POST` | `/api/auth/register` | Register a new user | ❌ |
| `POST` | `/api/auth/login` | Login and receive a JWT token | ❌ |

### Users

| Method | Endpoint | Description | Auth Required |
|---|---|---|---|
| `GET` | `/api/users/me` | Get current user profile | ✅ |
| `PUT` | `/api/users/me` | Update name | ✅ |
| `PUT` | `/api/users/me/password` | Change password | ✅ |

### Categories

| Method | Endpoint | Description | Auth Required |
|---|---|---|---|
| `GET` | `/api/categories` | List all categories for the user | ✅ |
| `POST` | `/api/categories` | Create a category | ✅ |
| `PUT` | `/api/categories/{id}` | Update a category | ✅ |
| `DELETE` | `/api/categories/{id}` | Delete a category | ✅ |

### Transactions

| Method | Endpoint | Description | Auth Required |
|---|---|---|---|
| `GET` | `/api/transactions` | List all transactions for the user | ✅ |
| `POST` | `/api/transactions` | Create a transaction | ✅ |
| `PUT` | `/api/transactions/{id}` | Update a transaction | ✅ |
| `DELETE` | `/api/transactions/{id}` | Delete a transaction | ✅ |
| `GET` | `/api/transactions/summary` | Get income/expense summary | ✅ |

---

## 🔐 Authentication Flow

This API uses **stateless JWT authentication**:

1. User registers or logs in via `/api/auth/register` or `/api/auth/login`.
2. On success, the server returns a **JWT token**.
3. The client includes the token in all subsequent requests using the `Authorization` header:
   ```
   Authorization: Bearer <your-jwt-token>
   ```
4. The `JwtAuthFilter` intercepts requests and validates the token before allowing access.

---

## 🗄️ Database Schema

Tables are automatically created by Hibernate (`spring.jpa.hibernate.ddl-auto=update`).

| Table | Description |
|---|---|
| `users` | Stores user accounts with hashed passwords |
| `categories` | Income/expense categories scoped per user |
| `transactions` | Individual financial transactions linked to a user and category |

---

## 🌐 CORS Configuration

By default, CORS is configured to allow requests from `http://localhost:5173` (the Vite frontend dev server). Update `app.cors.allowed-origins` in `application.properties` to change this.

---

## 📦 Build for Production

To build a runnable JAR:

```bash
mvn clean package -DskipTests
java -jar target/expensetracker-0.0.1-SNAPSHOT.jar
```

---

## 📝 Environment Variables Reference

| Property | Description | Default |
|---|---|---|
| `spring.datasource.url` | JDBC connection URL | H2 in-memory |
| `spring.datasource.username` | Database username | `sa` |
| `spring.datasource.password` | Database password | `password` |
| `jwt.secret` | Secret key for signing JWT tokens | (see properties) |
| `jwt.expiration` | JWT expiry in milliseconds | `86400000` (24h) |
| `app.cors.allowed-origins` | Frontend URL for CORS | `http://localhost:5173` |

---

## 🤝 Contributing

This is a portfolio project. Feel free to fork and use it as a starting point for your own projects!

---

## 📄 License

This project is open-source and available under the [MIT License](LICENSE).
