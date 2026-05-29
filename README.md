# CodeReview AI

CodeReview AI is a production-ready, full-stack AI-powered code review platform. It analyzes your GitHub repositories and provides code quality suggestions, security vulnerability warnings, and complexity analysis using advanced AI.

## Features

- **User Authentication**: Secure JWT-based authentication (Register/Login).
- **GitHub Integration**: Fetch and analyze code directly from public GitHub repositories.
- **AI-Powered Analysis**: Integrates with OpenAI API for deep code reviews, identifying security flaws and optimizing code.
- **History Dashboard**: Keeps a record of previously analyzed repositories and their scores.
- **Modern UI**: A responsive, glassmorphic UI built with React and Tailwind CSS.
- **Dockerized**: Fully containerized using Docker and Docker Compose for easy deployment.

## Tech Stack

- **Backend**: Java 21, Spring Boot 3, Spring Security, JWT, Spring Data JPA
- **Frontend**: React.js, Vite, Tailwind CSS, Framer Motion
- **Database**: PostgreSQL
- **Cache**: Redis
- **AI**: OpenAI API
- **Deployment**: Docker, Docker Compose

## Architecture

1. **Frontend**: React application running on Nginx (Dockerized).
2. **Backend**: Spring Boot application exposing RESTful APIs.
3. **Database**: PostgreSQL for storing users, roles, and review histories.
4. **Cache**: Redis for temporary caching (optional caching layer implementation).

## Setup Instructions

### Prerequisites
- Docker and Docker Compose installed.
- (Optional) Java 21 and Node 20 if running locally without Docker.

### Environment Variables
Create a `.env` file or export the following variables before running:
```env
OPENAI_API_KEY=your_openai_api_key_here
```

### Running with Docker Compose
To start the entire stack (PostgreSQL, Redis, Backend, Frontend):
```bash
docker-compose up --build -d
```
The application will be available at:
- **Frontend**: http://localhost
- **Backend API**: http://localhost:8080/api

## API Documentation
Once the backend is running, you can access the Swagger UI documentation at:
- `http://localhost:8080/swagger-ui.html`

## Deployment Guide
This project is configured for deployment on Render, Railway, or any VPS.
1. Install Docker on your VPS.
2. Clone this repository.
3. Export your `OPENAI_API_KEY`.
4. Run `docker-compose up -d --build`.

## Screenshots
*(Add screenshots here)*
![Login Screen](#)
![Dashboard](#)
![Review Details](#)

## License
MIT License
