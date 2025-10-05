# Email Reply Generator - Backend

A robust Spring Boot backend service that leverages Google's Gemini AI to generate intelligent and context-aware email replies.

## 🚀 Live Demo
- **Frontend**: http://13.60.219.40
- **Backend API**: http://13.60.219.40:9090
- **API Endpoint**: `POST /api/email/generate`

## 📋 Features

- 🤖 **AI-Powered Email Generation** - Utilizes Google Gemini AI for intelligent reply generation
- 🎭 **Multiple Tone Styles** - Professional, Casual, and Friendly response tones
- 🔧 **RESTful API** - Clean and well-structured REST endpoints
- 🐳 **Docker Containerized** - Easy deployment with Docker
- 🌐 **CORS Enabled** - Ready for frontend integration
- ⚡ **Spring Boot 3** - Modern Java framework with Spring AI integration

## 🛠️ Tech Stack

- **Backend Framework**: Spring Boot 3.x
- **AI Integration**: Spring AI with Gemini API
- **Java Version**: 17+
- **Build Tool**: Maven
- **Containerization**: Docker
- **Deployment**: AWS EC2

## 📚 API Documentation

### Generate Email Reply
```http
POST /api/email/generate
Content-Type: application/json
