-- Initialization SQL for DK3Cars Database
-- This file contains seed data for bookings, users, and payments

-- ================= USERS TABLE =================
INSERT INTO users (email, full_name, phone, address, city, state, zip_code, user_type, status, total_bookings, completed_bookings, total_spent, rating, created_at, updated_at) 
VALUES 
('rahul@email.com', 'Rahul Sharma', '9876543210', '123 MG Road', 'Delhi', 'Delhi', '110001', 'Customer', 'Active', 3, 2, 180000.00, 4.5, UNIX_TIMESTAMP() * 1000, UNIX_TIMESTAMP() * 1000),
('priya@email.com', 'Priya Singh', '9876543211', '456 Sector 15', 'Noida', 'Uttar Pradesh', '201301', 'Customer', 'Active', 2, 1, 120000.00, 4.8, UNIX_TIMESTAMP() * 1000, UNIX_TIMESTAMP() * 1000),
('amit@email.com', 'Amit Kumar', '9876543212', '789 Connaught Place', 'Delhi', 'Delhi', '110001', 'Customer', 'Active', 5, 4, 350000.00, 4.9, UNIX_TIMESTAMP() * 1000, UNIX_TIMESTAMP() * 1000),
('neha@email.com', 'Neha Patel', '9876543213', '321 Indiranagar', 'Bangalore', 'Karnataka', '560038', 'Customer', 'Active', 1, 0, 60000.00, 4.2, UNIX_TIMESTAMP() * 1000, UNIX_TIMESTAMP() * 1000),
('staff@email.com', 'Staff Member', '9876543214', '999 Corporate Building', 'Delhi', 'Delhi', '110001', 'Staff', 'Active', 0, 0, 0.00, 0.0, UNIX_TIMESTAMP() * 1000, UNIX_TIMESTAMP() * 1000);

-- ================= BOOKINGS TABLE =================
INSERT INTO bookings (
  customerName,
  customer_email,
  phone,
  carName,
  carImage,
  pickupLocation,
  dropLocation,
  status
) VALUES
(
  'Rahul Sharma',
  'rahul@email.com',
  '9876543210',
  1,
  'Toyota Fortuner',
  '/IMAGES/fortuner.jpg',
  'Delhi',
  'Noida',
  'Pending',
  UNIX_TIMESTAMP() * 1000,
  UNIX_TIMESTAMP() * 1000
);

-- ================= PAYMENT TABLE =================
CREATE TABLE payments (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    booking_id BIGINT,
    user_id BIGINT,
    customer_name VARCHAR(255),
    email VARCHAR(255),
    vehicle_name VARCHAR(255),
    amount DOUBLE,
    payment_method VARCHAR(100),
    transaction_id VARCHAR(100),
    utr VARCHAR(100),
    status VARCHAR(50),
    invoice_number VARCHAR(100),
    created_at DATETIME,
    updated_at DATETIME
);



-- Query to verify data
SELECT COUNT(*) as total_users FROM users;
SELECT COUNT(*) as total_bookings FROM bookings;
SELECT COUNT(*) as total_payments FROM payments;
SELECT COUNT(*) as total_vehicles FROM vehicles;

-- Statistics
SELECT status, COUNT(*) FROM bookings GROUP BY status;
SELECT status, COUNT(*) FROM payments GROUP BY status;
