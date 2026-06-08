# Vue.js + Java Spring Boot Login Application

A complete full-stack login application with Vue.js frontend and Java Spring Boot backend.

## Project Structure

```
project-copilot-test/
├── frontend/          # Vue.js application
│   ├── src/
│   │   ├── components/
│   │   │   ├── LoginPage.vue    # Login form component
│   │   │   └── Dashboard.vue    # Dashboard after login
│   │   ├── App.vue              # Root component
│   │   └── main.js              # Entry point
│   ├── index.html               # HTML template
│   ├── package.json             # Dependencies
│   └── vite.config.js           # Vite configuration
└── backend/           # Java Spring Boot API
    ├── src/
    │   ├── main/
    │   │   ├── java/com/example/login/
    │   │   │   ├── controller/AuthController.java
    │   │   │   ├── service/AuthService.java
    │   │   │   ├── dto/LoginRequest.java
    │   │   │   ├── dto/LoginResponse.java
    │   │   │   └── LoginBackendApplication.java
    │   │   └── resources/application.properties
    └── pom.xml                  # Maven configuration
```

## Features

- **Vue.js Frontend**: Modern, responsive login page with validation
- **Spring Boot Backend**: RESTful API with JWT authentication
- **CORS Support**: Configured for local development
- **Demo Credentials**: Ready to use for testing
  - Email: `demo@example.com`
  - Password: `password123`

## Frontend Setup

### Prerequisites
- Node.js 14+ and npm installed

### Installation

```bash
cd frontend
npm install
```

### Running the Frontend

```bash
npm run dev
```

The application will be available at `http://localhost:3000`

### Building for Production

```bash
npm run build
```

## Backend Setup

### Prerequisites
- Java 17+
- Maven 3.6+

### Installation

```bash
cd backend
mvn clean install
```

### Running the Backend

```bash
mvn spring-boot:run
```

The API will be available at `http://localhost:8080`

## API Endpoints

### Login
- **POST** `/api/auth/login`
- **Request Body:**
  ```json
  {
    "email": "demo@example.com",
    "password": "password123"
  }
  ```
- **Response:**
  ```json
  {
    "success": true,
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "email": "demo@example.com"
  }
  ```

### Validate Token
- **GET** `/api/auth/validate`
- **Headers:** `Authorization: Bearer <token>`
- **Response:**
  ```json
  {
    "valid": true,
    "message": "Token is valid"
  }
  ```

## Testing the Application

1. Start the backend server (runs on port 8080)
2. Start the frontend development server (runs on port 3000)
3. Open `http://localhost:3000` in your browser
4. Login with demo credentials:
   - Email: `demo@example.com`
   - Password: `password123`
5. After successful login, you'll see the dashboard with your email

## Configuration

### Frontend
- API base URL is configured in `vite.config.js` to proxy to `http://localhost:8080`

### Backend
- JWT secret and expiration are configured in `application.properties`
- Change `jwt.secret` to a secure value in production
- CORS is configured to allow requests from `http://localhost:3000`

## Security Notes

⚠️ **This is a demo application. For production use:**
- Store credentials in a database with hashed passwords
- Use secure JWT secret key
- Implement proper error handling
- Add rate limiting
- Use HTTPS
- Implement refresh tokens
- Add logout endpoint with token invalidation

## Technologies Used

### Frontend
- **Vue.js 3** - JavaScript framework
- **Vite** - Build tool
- **Axios** - HTTP client
- **CSS3** - Styling

### Backend
- **Spring Boot 3.1.5** - Java framework
- **Spring Security** - Authentication & authorization
- **JWT (JJWT)** - Token generation and validation
- **Maven** - Build tool

## License

MIT
