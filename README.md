# Expense Tracker - Backend

This is the backend for my Expense Tracker application. It is built using Spring Boot and provides REST APIs for user authentication, category management, transaction management, and user profile operations.

The backend uses JWT authentication to secure protected endpoints and PostgreSQL to store application data.

---

## Technologies Used

- Java 17
- Spring Boot 3.2.4
- Spring Security
- Spring Data JPA (Hibernate)
- PostgreSQL
- JWT (JJWT)
- Maven
- Lombok

---

## Project Structure

```
src/main/java/com/portfolio/expensetracker

├── config
│   └── SecurityConfig.java
│
├── controller
│   ├── AuthController.java
│   ├── UserController.java
│   ├── TransactionController.java
│   └── CategoryController.java
│
├── dto
│
├── exception
│
├── model
│
├── repository
│
├── security
│
├── service
│
└── ExpenseTrackerApplication.java
```

### Folder Overview

| Folder | Purpose |
|----------|----------|
| controller | Handles incoming HTTP requests |
| service | Contains business logic |
| repository | Communicates with the database |
| model | JPA entity classes mapped to database tables |
| dto | Objects used to transfer data between frontend and backend |
| security | JWT authentication and Spring Security configuration |
| exception | Global exception handling |

---

## Running the Project

### Requirements

- Java 17
- Maven
- PostgreSQL

Clone the repository.

```bash
git clone https://github.com/yourusername/expense-tracker.git
```

Navigate to the backend folder.

```bash
cd expense-tracker/backend
```

Update your database information inside:

```
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/expense_tracker
spring.datasource.username=postgres
spring.datasource.password=your_password
```

Run the application.

```bash
mvn spring-boot:run
```

The server starts on

```
http://localhost:8080
```

---

## Authentication

The application uses JWT authentication.

After a successful login or registration, the backend returns a JWT token.

Example:

```
Authorization: Bearer <JWT_TOKEN>
```

The frontend stores this token and sends it with every protected request.

Spring Security validates the token before allowing access to secured endpoints.

---

## API Endpoints

### Authentication

| Method | Endpoint |
|---------|----------|
| POST | /api/auth/register |
| POST | /api/auth/login |

### User

| Method | Endpoint |
|---------|----------|
| GET | /api/users/me |
| PUT | /api/users/me |
| PUT | /api/users/me/password |

### Categories

| Method | Endpoint |
|---------|----------|
| GET | /api/categories |
| POST | /api/categories |
| PUT | /api/categories/{id} |
| DELETE | /api/categories/{id} |

### Transactions

| Method | Endpoint |
|---------|----------|
| GET | /api/transactions |
| POST | /api/transactions |
| PUT | /api/transactions/{id} |
| DELETE | /api/transactions/{id} |
| GET | /api/transactions/summary |

---

## Database

The application contains three main tables.

### users

Stores user information.

- id
- name
- email
- password
- role

### categories

Stores income and expense categories.

- id
- name
- type
- created_at

### transactions

Stores every transaction created by a user.

- id
- user_id
- category_id
- amount
- description
- date
- type

Hibernate automatically creates and updates the database schema using:

```properties
spring.jpa.hibernate.ddl-auto=update
```

---

## Security

Spring Security is used to secure the API.

Protected endpoints require a valid JWT token.

The request passes through `JwtAuthFilter`, where the token is validated before the request reaches the controller.

Passwords are stored as encrypted hashes using BCrypt.


---

## Future Improvements

Some features that can be added later include:

- Pagination for transactions
- Export reports to PDF or CSV
- Monthly budget tracking
- Email verification
- Password reset
- Unit and integration tests

---

## 🐳 Docker & Render Deployment

### Local Development

Since `.env` is gitignored, load it manually before running:

```bash
# On Mac/Linux
bash run-local.sh

# On Windows (PowerShell) — load vars manually then run
Get-Content .env | ForEach-Object {
  if ($_ -match '^\s*([^#][^=]+)=(.*)$') {
    [System.Environment]::SetEnvironmentVariable($matches[1].Trim(), $matches[2].Trim(), 'Process')
  }
}
mvn spring-boot:run
```

### Deploy to Render

1. Push the backend to GitHub (`.env` is gitignored — never committed)
2. Go to [render.com](https://render.com) → **New** → **Web Service**
3. Connect your repo and set **Root Directory** to `backend`
4. Select **Docker** as the environment (Render auto-detects the `Dockerfile`)
5. Add the following **Environment Variables** in the Render dashboard:

| Key | Value |
|---|---|
| `DB_URL` | `jdbc:postgresql://<host>/<db>?sslmode=require&channel_binding=require` |
| `DB_USERNAME` | your Neon username |
| `DB_PASSWORD` | your Neon password |
| `JWT_SECRET` | your 256-bit hex secret |
| `JWT_EXPIRATION` | `86400000` |
| `CORS_ALLOWED_ORIGINS` | your frontend URL (e.g. `https://your-app.vercel.app`) |

> **Important:** Do NOT use a `.env` file on Render. Set variables directly in the dashboard. Spring Boot reads them natively as OS environment variables.

6. Click **Deploy** ✅
