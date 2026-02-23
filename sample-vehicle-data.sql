-- Sample Vehicle Data for Testing
-- Run these queries to populate the vehicle table with test data

INSERT INTO vehicles (name, brand, price, image, mileage, power, torque, rating, features, created_at, updated_at) 
VALUES 
('Honda City', 'Honda', 12.5, '/IMAGES/honda-city.png', 18.5, 121, 145, 4.5, 'Sunroof,ABS,Power Steering,Cruise Control', UNIX_TIMESTAMP() * 1000, UNIX_TIMESTAMP() * 1000),
('Maruti Suzuki Swift', 'Maruti Suzuki', 8.5, '/IMAGES/swift.png', 19.8, 101, 138, 4.3, 'ABS,Airbags,Power Steering,Touch Screen', UNIX_TIMESTAMP() * 1000, UNIX_TIMESTAMP() * 1000),
('Toyota Fortuner', 'Toyota', 35.0, '/IMAGES/fortuner.png', 11.5, 201, 500, 4.7, 'Sunroof,All Wheel Drive,Cruise Control,Touchscreen', UNIX_TIMESTAMP() * 1000, UNIX_TIMESTAMP() * 1000),
('Mahindra XUV700', 'Mahindra', 16.0, '/IMAGES/xuv700.png', 14.2, 200, 450, 4.6, 'ADAS,Sunroof,Panoramic Sunroof,All Wheel Drive', UNIX_TIMESTAMP() * 1000, UNIX_TIMESTAMP() * 1000),
('Hyundai Creta', 'Hyundai', 11.0, '/IMAGES/creta.png', 16.8, 123, 171, 4.4, 'Touchscreen,ABS,Cruise Control,Airbags', UNIX_TIMESTAMP() * 1000, UNIX_TIMESTAMP() * 1000),
('Kia Seltos', 'Kia', 13.5, '/IMAGES/seltos.png', 15.9, 123, 171, 4.5, 'Panoramic Sunroof,Touchscreen,All Wheel Drive', UNIX_TIMESTAMP() * 1000, UNIX_TIMESTAMP() * 1000),
('Skoda Slavia', 'Skoda', 13.0, '/IMAGES/slavia.png', 17.5, 113, 178, 4.3, 'Touchscreen,ABS,ESC,Airbags', UNIX_TIMESTAMP() * 1000, UNIX_TIMESTAMP() * 1000),
('Volkswagen Virtus', 'Volkswagen', 11.5, '/IMAGES/virtus.png', 18.2, 110, 175, 4.2, 'Touchscreen,ABS,ESC', UNIX_TIMESTAMP() * 1000, UNIX_TIMESTAMP() * 1000),
('BMW 3 Series', 'BMW', 60.0, '/IMAGES/bmw-3.png', 12.0, 320, 400, 4.8, 'Sunroof,Luxury Interior,Premium Sound System,All Wheel Drive', UNIX_TIMESTAMP() * 1000, UNIX_TIMESTAMP() * 1000),
('Mercedes-Benz C-Class', 'Mercedes-Benz', 65.0, '/IMAGES/merc-c.png', 11.8, 305, 405, 4.9, 'Sunroof,Luxury Interior,All Wheel Drive,Premium Sound System', UNIX_TIMESTAMP() * 1000, UNIX_TIMESTAMP() * 1000);

-- Query to verify data
SELECT * FROM vehicles;

-- Count vehicles
SELECT COUNT(*) as total_vehicles FROM vehicles;

-- Count by brand
SELECT brand, COUNT(*) as count FROM vehicles GROUP BY brand;

-- Vehicles with rating >= 4.5
SELECT * FROM vehicles WHERE rating >= 4.5 ORDER BY rating DESC;

-- Vehicles sorted by price
SELECT * FROM vehicles ORDER BY price ASC;

-- Vehicles in price range 10-20 lakhs
SELECT * FROM vehicles WHERE price BETWEEN 10 AND 20;
