# DK3 Cars - Backend Implementation Guide

## Overview
This is a complete backend implementation for the DK3 Cars rental management system. All HTML pages are now fully integrated with a robust Java/Spring Boot backend with database persistence.

## Technology Stack
- **Framework:** Spring Boot 4.0.1
- **Database:** MySQL/MariaDB
- **Build:** Maven
- **Language:** Java 17
- **ORM:** JPA/Hibernate
- **Libraries:** Lombok, Jackson

## Project Structure

### Entities
1. **Vehicle** - Car inventory management
2. **Booking** - Rental booking requests
3. **User** - Customer and staff management
4. **Payment** - Payment transaction tracking

### DTOs (Data Transfer Objects)
- `VehicleDTO`
- `BookingDTO`
- `UserDTO`
- `PaymentDTO`

### Repositories
- `VehicleRepository`
- `BookingRepository`
- `UserRepository`
- `PaymentRepository`

### Services
- `VehicleService`
- `BookingService`
- `UserService`
- `PaymentService`
- `DashboardService`

### Controllers
- `VehicleController` (REST API)
- `BookingController` (REST API)
- `UserController` (REST API)
- `PaymentController` (REST API)
- `DashboardController` (Statistics)
- `PageController` (HTML page routing)

### Frontend (JavaScript)
- `auth.js` - Authentication utilities
- `sidebar.js` - Sidebar navigation
- `dashboard.js` - Dashboard data loading
- `bookings.js` - Booking management
- `users.js` - User management
- `payments.js` - Payment management
- `vehicles.js` - Vehicle management

## API Endpoints

### Dashboard APIs

```
GET /api/dashboard
GET /api/dashboard/detailed
```

### Vehicle APIs

```
GET  /api/vehicles                      - Get all vehicles
POST /api/vehicles                      - Create new vehicle
GET  /api/vehicles/{id}                 - Get vehicle by ID
PUT  /api/vehicles/{id}                 - Update vehicle
DELETE /api/vehicles/{id}               - Delete vehicle
GET  /api/vehicles/brand/{brand}        - Get vehicles by brand
GET  /api/vehicles/price                - Get vehicles by price range
GET  /api/vehicles/rating/{rating}      - Get vehicles by rating
GET  /api/vehicles/name/{name}          - Get vehicles by name
```

### Booking APIs

```
GET  /api/bookings                      - Get all bookings
POST /api/bookings                      - Create new booking
GET  /api/bookings/recent               - Get recent bookings
GET  /api/bookings/{id}                 - Get booking by ID
PUT  /api/bookings/{id}                 - Update booking
DELETE /api/bookings/{id}               - Delete booking
GET  /api/bookings/status/{status}      - Get bookings by status
GET  /api/bookings/customer/{email}     - Get bookings by customer email
GET  /api/bookings/vehicle/{vehicleId}  - Get bookings for vehicle
POST /api/bookings/{id}/confirm         - Approve booking
POST /api/bookings/{id}/reject          - Reject booking
PUT  /api/bookings/{id}/status/{status} - Update booking status
```

### User APIs

```
GET  /api/users                         - Get all users
POST /api/users                         - Create new user
GET  /api/users/recent                  - Get recent users
GET  /api/users/{id}                    - Get user by ID
PUT  /api/users/{id}                    - Update user
DELETE /api/users/{id}                  - Delete user
GET  /api/users/email/{email}           - Get user by email
GET  /api/users/type/{userType}         - Get users by type
GET  /api/users/status/{status}         - Get users by status
PUT  /api/users/{id}/activity           - Update user activity
```

### Payment APIs

```
GET  /api/payments                      - Get all payments
POST /api/payments                      - Create new payment
GET  /api/payments/recent               - Get recent payments
GET  /api/payments/{id}                 - Get payment by ID
PUT  /api/payments/{id}                 - Update payment
DELETE /api/payments/{id}               - Delete payment
GET  /api/payments/status/{status}      - Get payments by status
GET  /api/payments/booking/{bookingId}  - Get payments for booking
GET  /api/payments/email/{email}        - Get payments by email
GET  /api/payments/transaction/{txnId}  - Get payment by transaction ID
POST /api/payments/{id}/confirm         - Confirm payment
POST /api/payments/{id}/refund          - Process refund
PUT  /api/payments/{id}/status/{status} - Update payment status
```

### Page Routing

```
GET /                           - Staff Dashboard
GET /staff-dashboard            - Staff Dashboard
GET /vehicle                    - Vehicles Management
GET /booking                    - Bookings Management
GET /payment                    - Payments Management
GET /user                       - Users Management
GET /available-car              - Available Cars
```

## Data Models

### Vehicle
```json
{
  "id": Long,
  "name": String,
  "brand": String,
  "price": Double,
  "image": String,
  "mileage": Double,
  "power": Integer,
  "torque": Integer,
  "rating": Double,
  "features": List<String>,
  "createdAt": Long,
  "updatedAt": Long
}
```

### Booking
```json
{
  "id": Long,
  "customerName": String,
  "customerEmail": String,
  "customerPhone": String,
  "vehicleId": Long,
  "vehicleName": String,
  "vehicleImage": String,
  "rentalPrice": Double,
  "pickupLocation": String,
  "dropLocation": String,
  "bookingDate": String,
  "pickupDate": String,
  "dropDate": String,
  "status": String,
  "fuelType": String,
  "transmissionType": String,
  "comments": String,
  "createdAt": Long,
  "updatedAt": Long
}
```

### User
```json
{
  "id": Long,
  "email": String,
  "fullName": String,
  "phone": String,
  "address": String,
  "city": String,
  "state": String,
  "zipCode": String,
  "profileImage": String,
  "userType": String,
  "status": String,
  "totalBookings": Long,
  "completedBookings": Long,
  "totalSpent": Double,
  "rating": Double,
  "lastLoginAt": String,
  "createdAt": Long,
  "updatedAt": Long
}
```

### Payment
```json
{
  "id": Long,
  "bookingId": Long,
  "userId": Long,
  "customerName": String,
  "email": String,
  "vehicleName": String,
  "amount": Double,
  "paymentMethod": String,
  "transactionId": String,
  "utr": String,
  "status": String,
  "paymentGateway": String,
  "invoiceNumber": String,
  "notes": String,
  "refundReason": String,
  "refundedAt": Long,
  "createdAt": Long,
  "updatedAt": Long
}
```

## Sample Request/Response

### Create Booking
```http
POST /api/bookings
Content-Type: application/json

{
  "customerName": "Rahul Sharma",
  "customerEmail": "rahul@email.com",
  "customerPhone": "9876543210",
  "vehicleId": 1,
  "vehicleName": "Toyota Fortuner",
  "vehicleImage": "/IMAGES/fortuner.jpg",
  "rentalPrice": 2500.00,
  "pickupLocation": "Delhi",
  "dropLocation": "Noida",
  "bookingDate": "2024-04-15",
  "pickupDate": "2024-04-20",
  "dropDate": "2024-04-25",
  "status": "Pending",
  "fuelType": "Diesel",
  "transmissionType": "Automatic",
  "comments": "Need AC on full"
}

Response: 201 Created
{
  "success": true,
  "message": "Booking created successfully",
  "data": {
    "id": 1,
    "customerName": "Rahul Sharma",
    ...
  }
}
```

### Create Payment
```http
POST /api/payments
Content-Type: application/json

{
  "bookingId": 1,
  "userId": 1,
  "customerName": "Rahul Sharma",
  "email": "rahul@email.com",
  "vehicleName": "Toyota Fortuner",
  "amount": 2500.00,
  "paymentMethod": "Credit Card",
  "transactionId": "TXN001",
  "utr": "UTR001",
  "status": "Pending",
  "paymentGateway": "Razorpay",
  "invoiceNumber": "INV001"
}

Response: 201 Created
```

### Create User
```http
POST /api/users
Content-Type: application/json

{
  "email": "customer@email.com",
  "fullName": "John Doe",
  "phone": "9876543210",
  "address": "123 Main St",
  "city": "Delhi",
  "state": "Delhi",
  "zipCode": "110001",
  "userType": "Customer",
  "status": "Active"
}

Response: 201 Created
```

## Database Schema

### Tables Created Automatically
- `vehicles` - Stores vehicle information
- `bookings` - Stores booking requests
- `users` - Stores user information
- `payments` - Stores payment transactions

### Default Database Configuration
- **Dialect:** MySQL
- **Driver:** mysql-connector-java
- **DDL Mode:** spring.jpa.hibernate.ddl-auto = update

## Installation & Setup

### 1. Prerequisites
- Java 17+
- Maven 3.6+
- MySQL 5.7+ or MariaDB

### 2. Database Setup
```sql
CREATE DATABASE dk3_cars;
```

### 3. Configuration
Update `application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/dk3_cars
    username: root
    password: your_password
  jpa:
    hibernate:
      ddl-auto: update
    database-platform: org.hibernate.dialect.MySQL8Dialect
```

### 4. Build & Run
```bash
# Build
mvn clean install

# Run
mvn spring-boot:run

# Or
java -jar target/DK3Cars-0.0.1-SNAPSHOT.jar
```

## Pages & Features

### 1. Staff Dashboard
- **URL:** `/staff-dashboard`
- **Features:**
  - Total vehicles count
  - Total bookings count
  - Pending, Approved, Rejected bookings
  - Recent bookings table
  - Sales statistics
  - Payment summaries
  - User activity

### 2. Vehicles Management
- **URL:** `/vehicle`
- **Features:**
  - Add new vehicle
  - View all vehicles
  - Edit vehicle details
  - Delete vehicle
  - Search by brand, price, rating

### 3. Bookings Management
- **URL:** `/booking`
- **Features:**
  - View all booking requests
  - Filter by status (Pending, Approved, Rejected)
  - Approve bookings
  - Reject bookings
  - View booking details
  - Edit booking information

### 4. Payments Management
- **URL:** `/payment`
- **Features:**
  - View all payments
  - Filter by status (Pending, Completed, Failed)
  - Confirm payments
  - Mark as failed
  - Process refunds
  - Track payment statistics

### 5. Users Management
- **URL:** `/user`
- **Features:**
  - View all users
  - View user details
  - Edit user information
  - Track user activity
  - Monitor user spending

## Frontend Integration

All HTML pages are connected with JavaScript files that:
1. **Fetch data** from REST APIs
2. **Display data** in tables/cards
3. **Handle actions** (Create, Read, Update, Delete)
4. **Auto-refresh** dashboard data
5. **Maintain sidebar** navigation

### Script Files Included
```html
<script src="/js/auth.js"></script>      <!-- Authentication -->
<script src="/js/sidebar.js"></script>   <!-- Navigation -->
<script src="/js/dashboard.js"></script> <!-- Dashboard -->
<script src="/js/bookings.js"></script>  <!-- Bookings -->
<script src="/js/users.js"></script>     <!-- Users -->
<script src="/js/payments.js"></script>  <!-- Payments -->
<script src="/js/vehicles.js"></script>  <!-- Vehicles -->
```

## Sample Data

The database is seeded with sample data in `sample-bookings-data.sql`:
- 5 sample users (4 customers, 1 staff)
- 5 sample bookings (Pending, Approved, Rejected status)
- 5 sample payments (Completed, Pending, Failed status)
- 5 sample vehicles

Run this script to load sample data:
```bash
mysql dk3_cars < sample-bookings-data.sql
```

## Error Handling

All APIs return consistent error responses:
```json
{
  "success": false,
  "message": "Error description"
}
```

HTTP Status Codes:
- `200` - OK (Success)
- `201` - Created (New resource created)
- `400` - Bad Request (Invalid data)
- `404` - Not Found (Resource not found)
- `500` - Internal Server Error

## Features Implemented

✅ Complete CRUD operations for all entities
✅ Dashboard with real-time statistics
✅ Booking management with status tracking
✅ Payment processing and tracking
✅ User management and activity tracking
✅ Vehicle inventory management
✅ Booking filtering and search
✅ Payment history and analytics
✅ User activity monitoring
✅ Responsive design
✅ Real-time data updates
✅ Status-based filtering
✅ API documentation
✅ Database persistence
✅ Transaction management

## Future Enhancements

1. Authentication & Authorization
2. Email notifications
3. SMS alerts
4. Payment gateway integration (Razorpay, Stripe)
5. Invoice generation
6. Receipt download
7. Driver management
8. Insurance tracking
9. Maintenance scheduling
10. Analytics & Reports

## Support

For any issues or questions, please contact the development team.
