
# TomatoLive 🍅

A real-time food delivery and rider dispatch backend built using Java and Spring Boot. TomatoLive manages orders, restaurants, delivery riders, rider locations, dispatch assignments, and live order tracking.

## Features

- **Authentication:** User registration and login using JWT authentication and password encryption.
- **Role model:** Customer, Restaurant, Rider, and Admin roles.
- **Order management:** Create orders, retrieve orders, and update order status.
- **Restaurant management:** Register and retrieve restaurant information.
- **Rider management:** Register riders and maintain rider availability and capacity.
- **Smart rider dispatch:** Find the nearest available rider using geographical distance calculations.
- **Capacity management:** Consider rider capacity when assigning orders.
- **Location tracking:** Store and retrieve rider location information.
- **Live tracking:** WebSocket and STOMP support for real-time tracking updates.
- **ETA calculation:** Estimate delivery time based on available location and distance data.
- **Asynchronous messaging:** RabbitMQ producer and consumer components for order dispatch events.

> Note: This README describes the current implementation. Advanced features such as Redis-based GEO storage, fully race-safe dispatch under high concurrency, payment webhooks, and AI support should not be considered complete unless separately implemented and tested.

## Technology Stack

| Component | Technology |
|---|---|
| Language | Java 21 |
| Backend framework | Spring Boot |
| Build tool | Maven |
| Database | MySQL |
| ORM | Spring Data JPA / Hibernate |
| Authentication | Spring Security and JWT |
| Password hashing | BCrypt |
| Messaging | RabbitMQ |
| Real-time communication | WebSocket / STOMP |
| API testing | Postman |
| IDE | Visual Studio Code |

## Project Structure

```text
tomatolive/
├── src/
│   ├── main/
│   │   ├── java/com/tomatolive/
│   │   │   ├── auth/
│   │   │   │   ├── controller/
│   │   │   │   ├── dto/
│   │   │   │   ├── entity/
│   │   │   │   ├── exception/
│   │   │   │   ├── repository/
│   │   │   │   ├── security/
│   │   │   │   └── service/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── entity/
│   │   │   ├── exception/
│   │   │   ├── messaging/
│   │   │   ├── order/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   ├── tracking/
│   │   │   ├── util/
│   │   │   └── TomatoliveApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── static/
│   └── test/
├── .gitignore
├── pom.xml
├── mvnw
└── mvnw.cmd
```

## Prerequisites

Install the following before running the project:

- Java Development Kit (JDK) 21
- MySQL Server
- RabbitMQ Server
- Git
- Postman (for API testing)

## Database Setup

Create the MySQL database:

```sql
CREATE DATABASE tomatolive_db;
```

Configure your database credentials using environment variables.

Example PowerShell configuration:

```powershell
$env:DB_PASSWORD = "your_mysql_password"
```

Do not commit real passwords or secret keys to GitHub.

## JWT Secret Setup

Generate a secure Base64-encoded 32-byte JWT key in PowerShell:

```powershell
$key = [Convert]::ToBase64String(
    (1..32 | ForEach-Object { Get-Random -Maximum 256 })
)
$env:JWT_SECRET = $key
```

Keep the secret private. Set it again whenever you open a new terminal session.

## Run the Application

Clone the repository:

```bash
git clone https://github.com/shreyaschittawar3-eng/TomatoLive.git
cd TomatoLive
```

On Windows, run the application using the Maven wrapper:

```powershell
.\mvnw.cmd clean compile
.\mvnw.cmd spring-boot:run
```

The backend runs at:

```text
http://localhost:8081
```

## API Endpoints

Base URL: `http://localhost:8081`

### Authentication

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register a customer |
| POST | `/api/auth/login` | Authenticate and receive a JWT |

### Orders

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/orders` | Create an order |
| GET | `/api/orders` | Retrieve all orders |
| GET | `/api/orders/{id}` | Retrieve an order |
| GET | `/api/orders/status/{status}` | Retrieve orders by status |
| PUT | `/api/orders/{orderId}/status` | Update order status |

### Restaurants

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/restaurants` | Register a restaurant |
| GET | `/api/restaurants` | Retrieve restaurants |
| GET | `/api/restaurants/{id}` | Retrieve a restaurant |

### Riders

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/riders` | Register a rider |
| GET | `/api/riders` | Retrieve riders |
| GET | `/api/riders/{id}` | Retrieve a rider |

### Dispatch

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/dispatch/{orderId}` | Assign the nearest eligible rider |

### Rider Locations

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/rider-locations` | Update rider location |
| GET | `/api/rider-locations/{riderId}` | Retrieve rider location history |

### Tracking and ETA

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/tracking/{orderId}` | Retrieve order and rider tracking details |
| GET | `/api/eta/{orderId}` | Retrieve estimated delivery time |

## Real-Time Tracking

The backend uses WebSocket with STOMP and SockJS support.

WebSocket endpoint:

```text
/ws-tracking
```

The application uses a simple in-memory message broker with the `/topic` destination prefix.

## Testing

Used Postman to test the REST APIs.

Recommended testing sequence:

1. Register a customer.
2. Log in and obtain the JWT.
3. Register a restaurant.
4. Register delivery riders.
5. Create an order.
6. Request rider dispatch.
7. Update rider location.
8. Retrieve order tracking information.
9. Check the estimated delivery time.

## Current Development Status

TomatoLive is under active development. The current repository contains the foundational backend, authentication, order and rider management, dispatch, messaging, and tracking components.

Further work can include stronger concurrent dispatch guarantees, optimized geospatial storage, payment integration, automated integration tests, and AI-powered customer support.

## Repository

GitHub: https://github.com/shreyaschittawar3-eng/TomatoLive
