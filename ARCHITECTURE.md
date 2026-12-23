
# TomatoLive – System Architecture

## 1. Project Overview

TomatoLive is a real-time food delivery backend built using Java 21 and Spring Boot. It manages customer authentication, food orders, restaurant operations, rider assignment, and live delivery tracking.

## 2. Technology Stack

- Backend: Java 21, Spring Boot
- Database: MySQL
- ORM: Spring Data JPA / Hibernate
- Authentication: Spring Security and JWT
- Messaging: RabbitMQ
- Real-time communication: WebSocket
- Build Tool: Maven
- API Testing: Postman

## 3. High-Level Architecture

```text
             Client / Postman
                    |
                    v
             Spring Boot API
                    |
          +---------+----------+
          |         |          |
          v         v          v
       Security   Controllers  Validation
       (JWT)         |
                     v
                  Services
                     |
          +----------+----------+
          |          |          |
          v          v          v
       Repositories RabbitMQ  Tracking
          |          |       (WebSocket)
          v          v          |
        MySQL    Dispatch       v
                 Consumer    Live Updates
```

## 4. Main Modules

### Authentication
- Customer registration and login.
- Password encryption using BCrypt.
- JWT-based authentication.
- Role-based access structure.

### Order Management
- Create and manage customer orders.
- Maintain order status.
- Validate order status transitions.
- Prevent invalid order operations.

### Restaurant Management
- Store restaurant information.
- Manage restaurant availability and order operations.

### Rider Management
- Store rider information.
- Track rider availability.
- Receive rider location updates.

### Dispatch Management
- Identify nearby available riders.
- Assign riders to delivery orders.
- Use RabbitMQ for asynchronous dispatch processing.

### Live Tracking
- Receive rider GPS coordinates.
- Calculate delivery distance and estimated arrival time.
- Send live updates through WebSocket.

## 5. Order Lifecycle

```text
PLACED
   |
   v
ACCEPTED
   |
   v
READY
   |
   v
PICKED_UP
   |
   v
DELIVERED
```

An order may be cancelled when permitted by the business rules.

## 6. Database Design

Main entities:

- User
- Order
- Restaurant
- Rider
- RiderLocation
- DispatchAssignment

MySQL stores application and delivery information.

## 7. Dispatch Flow

1. A customer creates an order.
2. The order is stored in MySQL.
3. A dispatch event is published to RabbitMQ.
4. The dispatch consumer processes the event.
5. The system searches for an available nearby rider.
6. A rider is assigned to the order.
7. The assignment and order information are updated.

## 8. Live Tracking Flow

1. Rider sends GPS location updates.
2. Backend stores the latest location.
3. Tracking service calculates distance and ETA.
4. WebSocket sends updates to subscribed clients.
5. Customer can view delivery progress.

## 9. Security

- JWT authentication.
- BCrypt password hashing.
- Role-based authorization structure.
- Request validation.

## 10. Future Enhancements

- Redis GEO for high-frequency rider location storage.
- Concurrent dispatch protection and timeout-based rider offers.
- Payment gateway webhook verification.
- AI-powered customer support.
- Automated integration and load testing.
- Production deployment and monitoring.
