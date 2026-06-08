# Frontend - Vue.js Login Application

Modern, responsive login page built with Vue.js 3 and Vite.

## Quick Start

```bash
npm install
npm run dev
```

Visit `http://localhost:3000`

## Directory Structure

```
frontend/
├── src/
│   ├── components/
│   │   ├── LoginPage.vue    # Login form
│   │   └── Dashboard.vue    # Post-login dashboard
│   ├── App.vue              # Root component
│   └── main.js              # Application entry
├── index.html               # HTML template
├── vite.config.js           # Vite config
└── package.json             # Dependencies
```

## Features

- Clean, modern UI with gradient background
- Form validation
- Error and success messages
- Loading state during login
- Session storage using localStorage
- Axios for HTTP requests

## Demo Credentials

- Email: `demo@example.com`
- Password: `password123`

## API Integration

The frontend communicates with the Java backend at `http://localhost:8080/api`.

Login endpoint: `POST /api/auth/login`

## Available Scripts

- `npm run dev` - Start development server
- `npm run build` - Build for production
- `npm run preview` - Preview production build
