# Backend - Spring Boot Login API

RESTful API for user authentication using Spring Boot and JWT.

## Quick Start

```bash
mvn clean install
mvn spring-boot:run
```

The API will start on `http://localhost:8080`

## Directory Structure

```
backend/
├── src/main/java/com/example/login/
│   ├── controller/AuthController.java       # API endpoints
│   ├── service/AuthService.java             # Business logic
│   ├── dto/
│   │   ├── LoginRequest.java                # Request DTO
│   │   └── LoginResponse.java               # Response DTO
│   └── LoginBackendApplication.java         # Spring Boot app
├── src/main/resources/
│   └── application.properties                # Configuration
└── pom.xml                                   # Maven config
```

## API Endpoints

### POST /api/auth/login

Authenticate user and receive JWT token.

**Request:**
```json
{
  "email": "demo@example.com",
  "password": "password123"
}
```

**Response (Success):**
```json
{
  "success": true,
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "email": "demo@example.com"
}
```

**Response (Error):**
```json
{
  "success": false,
  "message": "Invalid credentials"
}
```

### GET /api/auth/validate

Validate JWT token.

**Headers:** `Authorization: Bearer <token>`

**Response:**
```json
{
  "valid": true,
  "message": "Token is valid"
}
```

## Configuration

Edit `src/main/resources/application.properties`:

```properties
server.port=8080
jwt.secret=your-secret-key
jwt.expiration=3600000
spring.web.cors.allowed-origins=http://localhost:3000
```

## Demo Users

- Email: `demo@example.com`, Password: `password123`
- Email: `user@example.com`, Password: `user123`

## Dependencies

- Spring Boot 3.1.5
- Spring Security
- JJWT (JWT library)
- Java 17+

## Notes

This is a demo application. For production, implement:
- Database integration
- Password hashing (BCrypt)
- Refresh token mechanism
- Rate limiting
- Proper error handling
- HTTPS
