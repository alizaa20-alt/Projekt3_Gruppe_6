USE projekt3_gruppe_6_db;

INSERT INTO Customer
(first_name, last_name, email, phone_number)
VALUES
    ('Peter', 'Hansen', 'peter.hansen@gmail.com', '22334455'),
    ('Maria', 'Jensen', 'maria.jensen@gmail.com', '44556677'),
    ('Anders', 'Nielsen', 'anders.nielsen@gmail.com', '55667788'),
    ('Sofie', 'Larsen', 'sofie.larsen@gmail.com', '66778899'),
    ('Thomas', 'Pedersen', 'thomas.pedersen@gmail.com', '77889900'),
    ('Jaron', 'Kahalani', 'jaron.kahalani@gmail.com', '88990011'),
    ('Bjørn', 'Christensen', 'bjørn.christensen@gmail.com', '99001122');


INSERT INTO Car (license_plate, vehicle_number, brand, model, status, fuel_type, transmission)
VALUES
    ('AB12345', '1001', 'Fiat', '500C Connect 70HK', 'Lejet', 'Benzin', 'Manuel'),
    ('CD23456', '1002', 'Fiat', '500 Bellavita Cabriolet', 'Værksted', 'Diesel', 'Manuel'),
    ('EF34567', '1003', 'Mitsubishi', 'Space Star Invite+', 'Ledig', 'Benzin', 'Manuel'),
    ('GH45678', '1004', 'Peugeot', '208 Allure+ 100HK', 'Ledig', 'Benzin', 'Manuel'),
    ('IJ56789', '1005', 'Citroen', 'C3 VTR Sport 83HK', 'Lejet', 'Benzin', 'Automat'),
    ('KL67890', '1006', 'Opel', 'Corsa GS 100HK', 'Lejet', 'Diesel', 'Automat'),
    ('MN78901', '1007', 'Volkswagen', 'Polo 1.0 TSI', 'Ledig', 'Benzin', 'Manuel'),
    ('NO89012', '1008', 'Toyota', 'Yaris', 'Ledig', 'Diesel', 'Automat');

INSERT INTO Employee (username, password, role) VALUES
    ('dataregistrering', 'test123', 'DATA_ENTRY'),
    ('mekaniker', 'test123', 'DAMAGE_REPAIR'),
    ('forretningsudvikler', 'test123', 'BUSINESS_DEVELOPMENT');

INSERT INTO Location (city, street_name, street_number) VALUES
    ("Amager", "Løjtegårdsvej", 153),
    ("Ballerup", "Brydehusvej", 18),
    ("Hillerød", "Lokesvej", 2),
    ("Odense", "Egegårdsvej", 3),
    ("Esbjerg", "Spangsbjerg Møllevej",99);

INSERT INTO Rental_agreement (employee_id, car_id, customer_id, pickup_location_id,
                              return_location_id, subscription_type, price,
                              start_date, end_date)
VALUES(1, 2, 3, 1, 1, 'BASIC', 3699, '2026-06-13', '2026-12-13'),
      (1,1,1,4,4,'MEDIUM', 3299, '2026-12-10', '2027-12-10'),
      (1,6,5,3,3,'MINI', 3699, '2026-12-14', '2027-04-14'),
      (1,5,2,5,5,'MINI', 3699,'2026-08-11','2026-12-11'),
      (1,3,6,1,2,'PLUS', 3099, '2024-12-08', '2026-12-08');

INSERT INTO Damage_report (rental_agreement_id, report_date,total_price,employee_id)
VALUES(1,'2026-12-12',2500, 2),
      (5,'2026-12-09',0, 2);

INSERT INTO Damage(description,price,damage_report_id)
VALUES("Stor ridse på forruden", 1000, 1),
      ("Bule på siden af bilen", 600,1),
      ("Fladt dæk", 900, 1);