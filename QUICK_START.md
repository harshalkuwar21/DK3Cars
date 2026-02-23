# DK3 Cars - Quick Start Guide

## What Has Been Implemented

### ✅ Backend (Java/Spring Boot)

1. **4 New Entity Classes**
   - `Booking.java` - Booking management
   - `User.java` - User/Customer management
   - `Payment.java` - Payment tracking
   - (Vehicle already existed)

2. **4 New DTO Classes**
   - `BookingDTO.java`
   - `UserDTO.java`
   - `PaymentDTO.java`
   - (VehicleDTO already existed)

3. **4 New Mapper Classes**
   - `BookingMapper.java`
   - `UserMapper.java`
   - `PaymentMapper.java`
   - (VehicleMapper already existed)

4. **4 New Repository Interfaces**
   - `BookingRepository.java` - Database queries for bookings
   - `UserRepository.java` - Database queries for users
   - `PaymentRepository.java` - Database queries for payments
   - (VehicleRepository already existed)

5. **4 New Service Classes**
   - `BookingService.java` - Business logic for bookings
   - `UserService.java` - Business logic for users
   - `PaymentService.java` - Business logic for payments
   - `DashboardService.java` - Business logic for dashboard
   - (VehicleService already existed)

6. **5 REST API Controllers**
   - `BookingController.java` - Booking endpoints
   - `UserController.java` - User endpoints
   - `PaymentController.java` - Payment endpoints
   - `DashboardController.java` - Dashboard endpoints
   - (VehicleController already existed)

### ✅ Frontend (JavaScript)

1. **5 JavaScript Files**
   - `dashboard.js` - Dashboard data loading & rendering
   - `bookings.js` - Booking management UI
   - `users.js` - User management UI
   - `payments.js` - Payment management UI
   - `vehicles.js` - Vehicle management UI
   - `auth.js` - Authentication utilities
   - `sidebar.js` - Navigation sidebar

2. **HTML Pages Updated**
   - `staff-dashboard.html` - Connected to dashboard.js
   - `booking.html` - Connected to bookings.js
   - `payment.html` - Connected to payments.js
   - `user.html` - Connected to users.js
   - `vehicle.html` - Connected to vehicles.js

### ✅ Database

1. **SQL Scripts**
   - `sample-bookings-data.sql` - Sample data for testing

## How It Works

### Architecture Flow

```
HTML Pages (Frontend)
    ↓
JavaScript Files (AJAX Requests)
    ↓
REST API Controllers (Spring Boot)
    ↓
Service Layer (Business Logic)
    ↓
Repository Layer (Database Queries)
    ↓
Entity Classes (ORM/Database)
    ↓
MySQL Database
```

## Running the Application

### Step 1: Ensure MySQL is Running
```bash
# On Windows
mysql -u root -p

# Create database
CREATE DATABASE dk3_cars;
```

### Step 2: Build the Project
```bash
cd c:\Users\SAI\Downloads\DK3Cars\DK3Cars
mvn clean compile
```

### Step 3: Run the Application
```bash
mvn spring-boot:run
```

### Step 4: Access the Application
```
http://localhost:8080/staff-dashboard
```

## Available Endpoints

### Dashboard
- `GET /api/dashboard` - Get dashboard statistics

### Vehicles
- `GET /api/vehicles` - List all vehicles
- `POST /api/vehicles` - Create vehicle
- `PUT /api/vehicles/{id}` - Update vehicle
- `DELETE /api/vehicles/{id}` - Delete vehicle

### Bookings
- `GET /api/bookings` - List all bookings
- `POST /api/bookings` - Create booking
- `POST /api/bookings/{id}/confirm` - Approve booking
- `POST /api/bookings/{id}/reject` - Reject booking
- `PUT /api/bookings/{id}` - Update booking
- `DELETE /api/bookings/{id}` - Delete booking

### Users
- `GET /api/users` - List all users
- `POST /api/users` - Create user
- `GET /api/users/{id}` - Get user details
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user

### Payments
- `GET /api/payments` - List all payments
- `POST /api/payments` - Create payment
- `POST /api/payments/{id}/confirm` - Confirm payment
- `POST /api/payments/{id}/refund` - Process refund
- `PUT /api/payments/{id}` - Update payment
- `DELETE /api/payments/{id}` - Delete payment

## Key Features

### 1. Dashboard
- Real-time statistics
- Total vehicles, bookings, users
- Booking status breakdown
- Payment summaries
- Recent activity

### 2. Bookings Management
- Create booking requests
- View all bookings
- Approve/Reject bookings
- Filter by status
- Edit booking details

### 3. Users Management
- View all users
- Add new users
- Edit user information
- Track user activity
- Monitor spending

### 4. Payments Management
- Track all payments
- Confirm pending payments
- Mark failed payments
- Process refunds
- View payment history

### 5. Vehicle Management
- Add new vehicles
- View all vehicles
- Edit vehicle details
- Delete vehicles
- Sort by brand, price, rating

## Data Flow Example

### Creating a Booking:

1. **User fills form** in `booking.html`
2. **JavaScript** (bookings.js) captures data
3. **API Call** - `POST /api/bookings`
4. **Controller** validates and processes
5. **Service** calls repository
6. **Repository** saves to database
7. **Response** returned to JavaScript
8. **UI Updates** with new booking

### Loading Dashboard:

1. **Dashboard.html** loads
2. **dashboard.js** initializes
3. **Parallel API Calls:**
   - `GET /api/dashboard` → Stats
   - `GET /api/vehicles` → Vehicles
   - `GET /api/bookings` → Bookings
   - `GET /api/users` → Users
   - `GET /api/payments` → Payments
4. **Data rendered** in tables/cards
5. **Auto-refresh** every 60 seconds

## Database Tables Created

```
users
├── id (PK)
├── email (UNIQUE)
├── fullName
├── phone
├── userType (Customer/Staff/Admin)
├── status (Active/Inactive)
├── totalBookings
├── totalSpent
└── timestamps

bookings
├── id (PK)
├── vehicleId (FK)
├── customerName
├── customerEmail
├── customerPhone
├── status (Pending/Approved/Rejected)
├── pickupLocation
├── dropLocation
├── bookingDate
└── timestamps

payments
├── id (PK)
├── bookingId (FK)
├── amount
├── status (Pending/Completed/Failed/Refunded)
├── paymentMethod
├── transactionId
├── utr (UTR number)
└── timestamps

vehicles
├── id (PK)
├── name
├── brand
├── price
├── image
├── mileage
├── power
├── torque
├── rating
└── timestamps
```

## Testing the API

### Using cURL

```bash
# Get all bookings
curl http://localhost:8080/api/bookings

# Create a booking
curl -X POST http://localhost:8080/api/bookings \
  -H "Content-Type: application/json" \
  -d '{
    "customerName": "Rahul",
    "customerEmail": "rahul@email.com",
    "vehicleId": 1,
    "pickupLocation": "Delhi",
    "dropLocation": "Noida"
  }'

# Get all users
curl http://localhost:8080/api/users

# Get all payments
curl http://localhost:8080/api/payments

# Get dashboard stats
curl http://localhost:8080/api/dashboard
```

## Troubleshooting

### Issue: Build Error
**Solution:** Ensure Java 17+ and Maven 3.6+ are installed
```bash
java -version
mvn -version
```

### Issue: Database Connection Error
**Solution:** Check MySQL is running and credentials are correct
```bash
mysql -u root -p
SHOW DATABASES;
```

### Issue: Port Already in Use
**Solution:** Change port in application.yml
```yaml
server:
  port: 8081
```

### Issue: Data Not Showing
**Solution:** Load sample data
```bash
mysql dk3_cars < sample-bookings-data.sql
```

## Next Steps

1. ✅ All pages now have working backend
2. ✅ Database persistence implemented
3. ✅ All CRUD operations working
4. ✅ Dashboard connected to all data sources

**You can now:**
- Add/Edit/Delete vehicles from the vehicle page
- Create booking requests from the booking page
- Track payments from the payment page
- Manage users from the user page
- View all statistics on the dashboard

## File Structure
```
DK3Cars/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/carshowroom/DK3Cars/
│   │   │       ├── entity/
│   │   │       │   ├── Vehicle.java ✅
│   │   │       │   ├── Booking.java ✅ NEW
│   │   │       │   ├── User.java ✅ NEW
│   │   │       │   └── Payment.java ✅ NEW
│   │   │       ├── dto/
│   │   │       │   ├── VehicleDTO.java ✅
│   │   │       │   ├── BookingDTO.java ✅ NEW
│   │   │       │   ├── UserDTO.java ✅ NEW
│   │   │       │   └── PaymentDTO.java ✅ NEW
│   │   │       ├── mapper/
│   │   │       │   ├── VehicleMapper.java ✅
│   │   │       │   ├── BookingMapper.java ✅ NEW
│   │   │       │   ├── UserMapper.java ✅ NEW
│   │   │       │   └── PaymentMapper.java ✅ NEW
│   │   │       ├── repository/
│   │   │       │   ├── VehicleRepository.java ✅
│   │   │       │   ├── BookingRepository.java ✅ NEW
│   │   │       │   ├── UserRepository.java ✅ NEW
│   │   │       │   └── PaymentRepository.java ✅ NEW
│   │   │       ├── service/
│   │   │       │   ├── VehicleService.java ✅
│   │   │       │   ├── BookingService.java ✅ NEW
│   │   │       │   ├── UserService.java ✅ NEW
│   │   │       │   ├── PaymentService.java ✅ NEW
│   │   │       │   └── DashboardService.java ✅ NEW
│   │   │       ├── controller/
│   │   │       │   ├── VehicleController.java ✅
│   │   │       │   ├── BookingController.java ✅ NEW
│   │   │       │   ├── UserController.java ✅ NEW
│   │   │       │   ├── PaymentController.java ✅ NEW
│   │   │       │   ├── DashboardController.java ✅ NEW
│   │   │       │   └── PageController.java ✅
│   │   │       └── Dk3CarsApplication.java
│   │   └── resources/
│   │       ├── templates/
│   │       │   ├── staff-dashboard.html ✅ UPDATED
│   │       │   ├── vehicle.html ✅ UPDATED
│   │       │   ├── booking.html ✅ UPDATED
│   │       │   ├── payment.html ✅ UPDATED
│   │       │   └── user.html ✅ UPDATED
│   │       ├── static/js/
│   │       │   ├── auth.js ✅ NEW
│   │       │   ├── sidebar.js ✅ NEW
│   │       │   ├── dashboard.js ✅ NEW
│   │       │   ├── bookings.js ✅ NEW
│   │       │   ├── users.js ✅ NEW
│   │       │   ├── payments.js ✅ NEW
│   │       │   └── vehicles.js ✅ NEW
│   │       ├── data.sql
│   │       ├── sample-bookings-data.sql ✅ NEW
│   │       └── application.yml
│   └── test/
├── pom.xml
└── IMPLEMENTATION_GUIDE.md ✅ NEW
```

---

**Status:** ✅ COMPLETE - All HTML pages now have perfect working backend integrated with database persistence!
