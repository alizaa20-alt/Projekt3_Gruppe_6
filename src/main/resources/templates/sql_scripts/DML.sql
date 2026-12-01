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
    ('GH45678', '1004', 'Peugeot', '208 Allure+ 100HK', 'Lejet', 'El', 'Manuel'),
    ('IJ56789', '1005', 'Citroen', 'C3 VTR Sport 83HK', 'Ledig', 'Benzin', 'Automat'),
    ('KL67890', '1006', 'Opel', 'Corsa GS 100HK', 'I værksted', 'Diesel', 'Automat');

INSERT INTO Employee (username, password, role) VALUES
    ('dataregistrering', 'test123', 'DATAREGISTRERING'),
    ('mekaniker', 'test123', 'SKADE_OG_UDBEDRING'),
    ('forretningsudvikler', 'test123', 'FORRETNINGSUDVIKLING'
);
