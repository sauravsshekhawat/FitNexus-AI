# FitNexus AI - Backend

An intelligent fitness tracking web application built with Spring Boot, featuring JWT authentication, workout management, analytics, and leaderboards.

## 🚀 Features

### Core Features (Implemented)
- **User Authentication**: JWT-based signup/login system
- **Workout Management**: Full CRUD operations for workouts
- **Leaderboard System**: Rank users by total calories burned
- **Analytics API**: Workout statistics and insights
- **Security**: Role-based access control with Spring Security

### Planned Features (Future)
- **AI Workout Recommendations**: Integration with external AI service
- **Advanced Analytics**: Machine learning insights
- **Social Features**: Friend connections and challenges

## 🛠️ Tech Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Security** with JWT
- **Spring Data JPA**
- **MySQL Database**
- **Maven**
- **Lombok**
- **JWT (jjwt)**

## 📁 Project Structure

```
src/main/java/com/fitnexus/
├── config/          # Configuration classes
├── controller/      # REST API controllers
├── dto/            # Data Transfer Objects
├── exception/      # Global exception handling
├── model/          # JPA entities
├── repository/     # Data access layer
├── security/       # JWT and security components
└── service/        # Business logic layer
```

## 🚀 Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+
- IDE (IntelliJ IDEA, Eclipse, or VS Code)

### Database Setup

1. Create a MySQL database:
```sql
CREATE DATABASE fitnexus_ai;
```

2. Update database credentials in `src/main/resources/application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/fitnexus_ai?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
    username: your_username
    password: your_password
```

### Running the Application

1. Clone the repository:
```bash
git clone <repository-url>
cd fitnexus-ai
```

2. Build the project:
```bash
mvn clean install
```

3. Run the application:
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080/api/v1`

## 📚 API Documentation

### Base URL
```
http://localhost:8080/api/v1
```

### Authentication Endpoints

#### User Signup
```http
POST /auth/signup
Content-Type: application/json

{
  "username": "john_doe",
  "email": "john@example.com",
  "password": "password123",
  "firstName": "John",
  "lastName": "Doe"
}
```

#### User Login
```http
POST /auth/login
Content-Type: application/json

{
  "username": "john_doe",
  "password": "password123"
}
```

### Workout Endpoints

#### Create Workout
```http
POST /workouts
Authorization: Bearer <jwt_token>
Content-Type: application/json

{
  "exerciseName": "Bench Press",
  "sets": 3,
  "reps": 10,
  "weight": 80.0,
  "durationSeconds": 300,
  "caloriesBurned": 150
}
```

#### Get User Workouts
```http
GET /workouts
Authorization: Bearer <jwt_token>
```

#### Get Workout by ID
```http
GET /workouts/{workoutId}
Authorization: Bearer <jwt_token>
```

#### Update Workout
```http
PUT /workouts/{workoutId}
Authorization: Bearer <jwt_token>
Content-Type: application/json

{
  "exerciseName": "Bench Press",
  "sets": 4,
  "reps": 12,
  "weight": 85.0,
  "durationSeconds": 350,
  "caloriesBurned": 180
}
```

#### Delete Workout
```http
DELETE /workouts/{workoutId}
Authorization: Bearer <jwt_token>
```

### Analytics Endpoints

#### Get Calories Burned
```http
GET /workouts/analytics/calories?startDate=2024-01-01T00:00:00
Authorization: Bearer <jwt_token>
```

#### Get Workout Count
```http
GET /workouts/analytics/count?startDate=2024-01-01T00:00:00
Authorization: Bearer <jwt_token>
```

#### Get Exercise Statistics
```http
GET /workouts/analytics/exercises
Authorization: Bearer <jwt_token>
```

### Leaderboard Endpoints

#### Get Leaderboard
```http
GET /leaderboard
Authorization: Bearer <jwt_token>
```

## 🔐 Security

- JWT-based authentication
- Password encryption with BCrypt
- Role-based access control
- CORS configuration for frontend integration
- Input validation and sanitization

## 📊 Data Models

### User Entity
- Basic user information (username, email, password)
- Personal details (firstName, lastName)
- Fitness metrics (totalCaloriesBurned)
- Role-based permissions

### Workout Entity
- Exercise details (name, sets, reps, weight)
- Performance metrics (duration, calories burned)
- Timestamps (workout date, created, updated)
- User association

## 🧪 Testing

Run tests with Maven:
```bash
mvn test
```

## 🚀 Deployment

### Production Considerations
- Update JWT secret in production
- Configure proper database credentials
- Set appropriate logging levels
- Enable HTTPS
- Configure proper CORS origins

### Docker Support (Future)
- Dockerfile and docker-compose.yml will be added
- Containerized deployment options

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📝 License

This project is licensed under the MIT License.

## 🆘 Support

For support and questions:
- Create an issue in the repository
- Contact the development team

## 🔮 Roadmap

### Phase 2 (Next Release)
- AI workout recommendation engine
- Advanced analytics dashboard
- Social features and challenges
- Mobile app API endpoints

### Phase 3 (Future)
- Machine learning insights
- Integration with fitness devices
- Real-time workout tracking
- Community features
