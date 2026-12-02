# Course Registration Project

Spring Boot REST API with course CRUD operations and DAO authentication.

## Requirements
- Java 21
- Maven

## Run the project
From the project folder, run:

```bash
mvn spring-boot:run
```

The application starts at `http://localhost:8080`.

## Login details for testing
- Username: `student`
- Password: `student123`

Use HTTP Basic authentication in Postman (Authorization tab -> Basic Auth).

## Course API endpoints

| Method | URL | Purpose |
|---|---|---|
| GET | `/api/courses` | View all courses |
| GET | `/api/courses/1` | View course with ID 1 |
| POST | `/api/courses` | Add a course |
| PUT | `/api/courses/1` | Update course with ID 1 |
| DELETE | `/api/courses/1` | Delete course with ID 1 |

All endpoints require the demo login details.

## Sample JSON

Use this JSON body for POST:

```json
{
  "courseName": "Java Programming",
  "description": "Introduction to Java",
  "duration": 45
}
```

For PUT, send the updated values in the same JSON format.

## How DAO authentication works
1. `UserDetailsService` loads the user's details.
2. `PasswordEncoder` encodes and checks the password.
3. `DaoAuthenticationProvider` authenticates the username and password.
4. `SecurityFilterChain` protects the API endpoints.

Note: This project uses an in-memory demo user so the assignment can be tested easily. For a real application, store users securely in a database.
