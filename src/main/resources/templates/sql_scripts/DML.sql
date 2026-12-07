USE projekt3_gruppe6_db;

INSERT INTO Customer
(first_name, last_name, email, phone_number)
VALUES
    ('Peter', 'Hansen', 'peter.hansen@gmail.com', '22334455'),
    ('Maria', 'Jensen', 'maria.jensen@gmail.com', '44556677'),
    ('Anders', 'Nielsen', 'anders.nielsen@gmail.com', '55667788'),
    ('Sofie', 'Larsen', 'sofie.larsen@gmail.com', '66778899'),
    ('Thomas', 'Pedersen', 'thomas.pedersen@gmail.com', '77889900');

INSERT INTO Car (license_plate, vehicle_number, brand, model, status, fuel_type, transmission)
VALUES
    ('AB12345', '1001', 'Fiat', '500C Connect 70HK', 'Ledig', 'Benzin', 'Manuel'),
    ('CD23456', '1002', 'Fiat', '500 Bellavita Cabriolet', 'Lejet', 'Diesel', 'Manuel'),
    ('EF34567', '1003', 'Mitsubishi', 'Space Star Invite+', 'Ledig', 'Benzin', 'Manuel'),
    ('GH45678', '1004', 'Peugeot', '208 Allure+ 100HK', 'Lejet', 'Benzin', 'Manuel'),
    ('IJ56789', '1005', 'Citroen', 'C3 VTR Sport 83HK', 'Ledig', 'Benzin', 'Automat'),
    ('KL67890', '1006', 'Opel', 'Corsa GS 100HK', 'Værksted', 'Diesel', 'Automat');

INSERT INTO Employee (username, password, role) VALUES
    ('dataregistrering', 'test123', 'DATA_ENTRY'),
    ('mekaniker', 'test123', 'DAMAGE_REPAIR'),
    ('forretningsudvikler', 'test123', 'BUSINESS_DEVELOPMENT'),
    ('demo', 'demo', 'DATA_ENTRY');

INSERT INTO Location (city, street_name, street_number) VALUES
    ("Amager", "Løjtegårdsvej", 153),
    ("Ballerup", "Brydehusvej", 18),
    ("Hillerød", "Lokesvej", 2),
    ("Odense", "Egegårdsvej", 3),
    ("Esbjerg", "Spangsbjerg Møllevej",99);

INSERT INTO Rental_agreement (employee_id, car_id, customer_id, pickup_location_id, return_location_id, subscription_type, price, start_date, end_date) VALUES
    (1, 2, 1, 1, 1,'BASIC',3499.00,DATE_SUB(CURRENT_DATE(), INTERVAL 10 DAY),DATE_ADD(DATE_SUB(CURRENT_DATE(), INTERVAL 10 DAY),INTERVAL 6 MONTH));