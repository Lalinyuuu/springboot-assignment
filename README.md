# Spring Boot Demo Project

Spring Boot application with JWT Authentication, CRUD operations, and Supabase Storage integration.

## 🚀 Features

- **User Management**: User registration and authentication
- **JWT Authentication**: Secure token-based authentication
- **Note CRUD**: Full CRUD operations for notes
- **File Upload**: Supabase Storage integration for file uploads
- **RESTful API**: Clean REST API design with DTOs

## 📋 Prerequisites

- Java 21 or higher
- Maven 3.6+
- PostgreSQL (Supabase)
- Supabase account for storage

## ⚙️ Setup

1. Clone the repository
2. Configure `application-local.properties` with your database credentials
3. Run the application:
   ```bash
   ./mvnw spring-boot:run
   ```

## 📚 API Endpoints

### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login user

### Notes (Requires Authentication)
- `GET /api/notes` - Get all notes
- `GET /api/notes/{id}` - Get note by ID
- `POST /api/notes` - Create new note
- `PUT /api/notes/{id}` - Update note
- `DELETE /api/notes/{id}` - Delete note

### Files (Requires Authentication)
- `POST /api/files/upload` - Upload file
- `DELETE /api/files/{fileName}` - Delete file

## 🛠️ Technologies

- Spring Boot 3.5.7
- Spring Security
- Spring Data JPA
- PostgreSQL
- JWT (JSON Web Tokens)
- Lombok
- Supabase Storage

## 📝 License

This project is for educational purposes.

