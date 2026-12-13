# Car Rental API

A REST API for managing a car rental business: cars, customers, branches and rentals.
Built with Java 21, Spring Boot and MySQL.

> **Status:** Work in progress. This is a learning project that is being developed step by step.

## Tech Stack

- **Java 21**
- **Spring Boot** (Web MVC, Data JPA)
- **MySQL**
- **Lombok**
- **Maven**
- **Spring Security** (HTTP Basic)

## Domain Model

| Entity | Table | Description |
|---|---|---|
| `Car` | `cars` | Cars: brand, model, daily price, year, segment, availability |
| `Customer` | `customers` | Customers: first name, last name, age, driving license year |
| `Branch` | `branches` | Branches: name, city, address |
| `Rental` | `rentals` | Rentals: car, customer, pickup branch, dates, total price |

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/cars` | List all cars |
| GET | `/api/cars/{id}` | Get a car by id |
| POST | `/api/cars` | Add a new car |
| PUT | `/api/cars/{id}` | Update a car |
| DELETE | `/api/cars/{id}` | Delete a car |
| GET | `/api/customers` | List all customers |
| GET | `/api/customers/{id}` | Get a customer by id |
| POST | `/api/customers` | Add a new customer |
| PUT | `/api/customers/{id}` | Update a customer |
| DELETE | `/api/customers/{id}` | Delete a customer |
| GET | `/api/branches` | List all branches |
| GET | `/api/branches/{id}` | Get a branch by id |
| POST | `/api/branches` | Add a new branch |
| PUT | `/api/branches/{id}` | Update a branch |
| DELETE | `/api/branches/{id}` | Delete a branch |

More endpoints will be added as the project grows.

## Authentication

All endpoints require HTTP Basic authentication. Requests without valid credentials return `401 Unauthorized`.

- User information is stored in `users` table in database.
- Passwords are stored hashed using BCrypt.
- When the application starts, an admin user is created if one does not already exist in the table. The username and password are retrieved from the configuration.

The username and password are not stored in the code. They are read from configuration (see Setup and Running with Docker).

Example with curl (you will be asked for the password):

```bash
curl -u your_username http://localhost:8080/api/branches
```

In Postman: Authorization tab → Basic Auth → enter your username and password.

## Error Handling

When a requested resource does not exist, the API returns `404 Not Found` with a JSON body:

```json
{
  "status": 404,
  "message": "Car not found with id: 999"
}
```

This applies to `GET`, `PUT` and `DELETE` requests on `/api/cars/{id}`, `/api/customers/{id}` and `/api/branches/{id}`.


When a request body is invalid, the API returns `400 Bad Request` with the invalid fields:

```json
{
  "status": 400,
  "errors": {
    "name": "must not be blank",
    "city": "must not be blank"
  }
}
```

Currently this applies to `POST /api/branches`: `name`, `city` and `address` are required.


## Getting Started

### Prerequisites

- JDK 21
- MySQL 8 or later

### Setup

1. Clone the repository:

```bash
   git clone https://github.com/elif7707/car-rental-api.git
   cd car-rental-api
```

2. Create `src/main/resources/application-local.properties` with your MySQL password and the admin user:

```properties
spring.datasource.password=your_password
app.admin.username=your_username
app.admin.password=your_app_password
```

This file is listed in `.gitignore`, so your password is never committed.

3. Run the application:

```bash
   ./mvnw spring-boot:run
```

The `car_rental` database is created automatically on first run.

### Rentals

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/rentals` | List all rentals |
| POST | `/api/rentals` | Create a rental |

Example request:

```json
{
    "carId": 3, "customerId": 3, "pickupBranchId": 3,
    "startDate": "2026-12-20", "endDate": "2026-12-22"
}
```
Example response:

```json
{
     "carBrand": "Toyota",
     "carModel": "Corolla",
     "startDate": "2026-12-20",
     "endDate": "2026-12-22",
     "rentalId": 3,
     "customerFirstName": "Sofia",
     "customerLastName": "Rossi",
     "branchName": "Le Marais Branch",
     "totalPrice": 3600.0
}
```
Rental endpoints return a response DTO (`RentalResponse`) instead of the entity, so only the needed fields are exposed.

Rules:
- The total price is calculated automatically: number of days (start and end included) × daily price.
- The end date cannot be before the start date → `400`
- The car must be available (`available = true`) → otherwise `409`
- The car cannot be rented for overlapping dates → `409`
- The car, customer and branch must exist → otherwise `404`

## Running with Docker

Requirements: only Docker (Java, Maven and MySQL run inside containers).

1. Create your `.env` file from the example and fill in your own values
   (MySQL password, app username and app password):
```
   cp .env.example .env
```
`APP_USER_NAME` and `APP_USER_PASSWORD` in `.env` are the credentials of the admin user created on first startup.

2. Start the app and the database:
   ```
   docker compose up --build
   ```
3. The API is available at `http://localhost:8080`.

The MySQL data is stored in a Docker volume, so it is kept when containers are removed.

### Sample data

When running with Docker, the database is filled with sample data on startup (`src/main/resources/data.sql`):
3 branches, 5 cars (one of them not available), 3 customers and 2 rentals.

You can try the API right away with your username and password (Basic Auth), for example `GET http://localhost:8080/api/cars`.

Sample data is only loaded in Docker (`SPRING_SQL_INIT_MODE: always` in `docker-compose.yml`).
When running the app locally (e.g. from the IDE), your own database is not changed.
Restarting the app does not create duplicates. To reset the database to the sample data, use `docker compose down -v`.

To stop: `Ctrl+C` or `docker compose down`. To also delete the data: `docker compose down -v`.

You can connect to MySQL with a database tool (such as MySQL Workbench) at `127.0.0.1:3307`, using the user `root` and the `MYSQL_ROOT_PASSWORD` from `.env`.

## How this project was built

I built this project step by step while learning Java and Spring Boot.
I used an AI assistant as a tutor to explain concepts and review my code.
The translation of names from Turkish to English was done with AI assistance.

## Roadmap

- [x] CRUD operations for all entities
- [x] Error handling (404 for missing resources)
- [x] Rental feature linking customers, cars and branches
- [x] Running with Docker
- [x] Request validation (branches)
- [x] Authentication (HTTP Basic)
- [x] Users stored in the database with BCrypt-hashed passwords