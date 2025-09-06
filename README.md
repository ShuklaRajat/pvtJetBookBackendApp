# Private Jet Booking API

A Spring Boot 3 based RESTful API for managing private jet bookings. This application provides endpoints for managing users, aircrafts, and bookings with proper validation and error handling.

## Features

- User management (CRUD operations)
- Aircraft management (CRUD operations)
- Booking management (CRUD operations)
- Aircraft availability checking
- Input validation
- Proper error handling
- API documentation with Swagger/OpenAPI

## Prerequisites

- Java 17 or higher
- Gradle 7.6 or higher
- PostgreSQL 12 or higher
- Maven 3.8 or higher

## Setup

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd private-jet-booking
   ```

2. **Database Setup**
   - Create a new PostgreSQL database named `privatejet_booking`
   - Update the database credentials in `src/main/resources/application.properties`

3. **Build the application**
   ```bash
   ./gradlew clean build
   ```

4. **Run the application**
   ```bash
   ./gradlew bootRun
   ```

   The application will start on `http://localhost:8080/api`

## API Documentation

Once the application is running, you can access:

- **Swagger UI**: http://localhost:8080/api/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/api/v3/api-docs

## API Endpoints

### Users
- `GET /api/v1/users` - Get all users
- `GET /api/v1/users/{id}` - Get user by ID
- `POST /api/v1/users` - Create a new user
- `PUT /api/v1/users/{id}` - Update a user
- `DELETE /api/v1/users/{id}` - Delete a user

### Aircrafts
- `GET /api/v1/aircrafts` - Get all aircrafts
- `GET /api/v1/aircrafts/{id}` - Get aircraft by ID
- `POST /api/v1/aircrafts` - Create a new aircraft
- `PUT /api/v1/aircrafts/{id}` - Update an aircraft
- `DELETE /api/v1/aircrafts/{id}` - Delete an aircraft
- `GET /api/v1/aircrafts/available` - Get all available aircrafts

### Bookings
- `GET /api/v1/bookings` - Get all bookings
- `GET /api/v1/bookings/{id}` - Get booking by ID
- `POST /api/v1/bookings` - Create a new booking
- `PUT /api/v1/bookings/{id}` - Update a booking
- `DELETE /api/v1/bookings/{id}` - Cancel a booking
- `GET /api/v1/bookings/user/{userId}` - Get all bookings for a user
- `GET /api/v1/bookings/check-availability?aircraftId={id}&startDate={date}&endDate={date}` - Check aircraft availability

## Project Structure

```
src/main/java/com/privatejet/booking/
├── config/           # Configuration classes
├── controller/       # REST controllers
├── dto/              # Data Transfer Objects
├── exception/        # Exception handling
├── mapper/           # Mappers between entities and DTOs
├── model/            # JPA entities
├── repository/       # JPA repositories
└── service/          # Business logic
    └── impl/         # Service implementations
```

## Technologies Used

- **Spring Boot 3** - Application framework
- **Spring Data JPA** - Data access
- **Hibernate** - ORM
- **PostgreSQL** - Database
- **MapStruct** - Object mapping
- **Lombok** - Boilerplate reduction
- **Validation API** - Input validation
- **OpenAPI/Swagger** - API documentation

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a new Pull Request

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.
