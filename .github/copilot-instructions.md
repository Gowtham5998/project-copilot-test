# Copilot Instructions

This is a full-stack Vue.js + Java Spring Boot login application with the following components:

## Project Setup Status

### Frontend (Vue.js 3)
- ✅ Vite development server configured
- ✅ Login page with form validation
- ✅ Dashboard component for authenticated users
- ✅ Axios HTTP client integrated
- ✅ localStorage for session management

### Backend (Spring Boot 3)
- ✅ RESTful API with JWT authentication
- ✅ CORS configuration for localhost:3000
- ✅ Login endpoint `/api/auth/login`
- ✅ Token validation endpoint `/api/auth/validate`
- ✅ Demo users for testing

## Demo Credentials

- Email: `demo@example.com`
- Password: `password123`

## Running the Application

### Terminal 1 - Backend
```bash
cd backend
mvn clean install
mvn spring-boot:run
```
Backend runs on: `http://localhost:8080`

### Terminal 2 - Frontend
```bash
cd frontend
npm install
npm run dev
```
Frontend runs on: `http://localhost:3000`

## Key Features

1. **Vue.js Frontend**
   - Modern, responsive UI
   - Form validation
   - Error handling
   - Session persistence

2. **Spring Boot Backend**
   - JWT token generation
   - Demo user authentication
   - CORS support
   - Token validation endpoint

## File Locations

Frontend: [frontend/src](frontend/src)
Backend: [backend/src](backend/src)

## Architecture

- Frontend communicates with backend via HTTP/REST
- Vite dev server proxies API requests to backend
- JWT tokens stored in localStorage
- No database (uses in-memory storage for demo)
