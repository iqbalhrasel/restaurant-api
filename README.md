# Restaurant Management System

A full-stack real-time Restaurant Management System built with **Spring Boot (Backend)** and **Vue.js (Frontend)**.  
It supports order management from customer to kitchen to delivery using **WebSocket for real-time updates**.

---

## Features

### Users
- Browse menu items
- Place orders (registered & guest users)
- Track order status in real-time

### Admin
- Manage categories and products
- Manage banners and settings
- Monitor all orders

### Kitchen Staff
- Receive new orders instantly (WebSocket)
- Start preparing orders
- Mark orders as completed

### Delivery Flow
- Orders are sent from kitchen to delivery stage
- Real-time status updates across all roles

---

## Order Workflow

1. Customer places an order
2. Admin receives order instantly
3. Admin forwards to kitchen
4. Kitchen staff:
    - Starts preparing
    - Marks as ready
5. Delivery team receives order
6. Order completed

---

## Tech Stack

### Backend
- Java
- Spring Boot
- Spring Security (JWT Authentication)
- Spring WebSocket
- JPA / Hibernate
- MySQL

### Other Tools
- Flyway (DB migrations)
- Maven

---

## Real-time Communication

This project uses **WebSocket (STOMP over SockJS)** to:
- Push new orders instantly
- Update order status live
- Sync admin, kitchen dashboards

---

## Authentication

- JWT-based authentication
- Role-based access control:
    - Admin
    - Kitchen Staff
    - Customer

---

## Database Design

Core entities include:
- Users
- Categories
- Products
- Orders
- Order Items
- Locations
- Charges
- Banners

---

## Installation

### Backend
```bash
git clone https://github.com/iqbalhrasel/restaurant-api.git
mvn spring-boot:run