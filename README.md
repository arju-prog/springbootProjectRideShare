# RideShare Backend

A simple Ride Sharing backend built with Spring Boot, MongoDB, and JWT Authentication.

## Prerequisites

- **Java 17** or higher
- **Maven**
- **MongoDB** (running locally on default port 27017)

## Getting Started

### 1. Database Setup
Ensure MongoDB is installed and running.
```bash
brew tap mongodb/brew
brew install mongodb-community
brew services start mongodb-community
```

### 2. Build the Application
Navigate to the project directory:
```bash
cd rideshare
```
Build the project using Maven:
```bash
mvn clean install
```

### 3. Run the Application
Start the Spring Boot application:
```bash
mvn spring-boot:run
```
The application will start on **port 8081**.

## API Endpoints

### Authentication
- **Register**: `POST /api/auth/register`
- **Login**: `POST /api/auth/login`

### Rides (User)
- **Request Ride**: `POST /api/v1/rides` (Requires Token)
- **My Rides**: `GET /api/v1/user/rides` (Requires Token)

### Rides (Driver)
- **View Requests**: `GET /api/v1/driver/rides/requests` (Requires Token)
- **Accept Ride**: `POST /api/v1/driver/rides/{id}/accept` (Requires Token)
- **Complete Ride**: `POST /api/v1/rides/{id}/complete` (Requires Token)

## Testing
You can test the API using `curl` commands. See the project walkthrough or use the examples below:

**Login Example:**
```bash
curl -X POST http://localhost:8081/api/auth/login \
-H "Content-Type: application/json" \
-d '{"username":"john","password":"1234"}'
```
