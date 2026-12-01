CREATE DATABASE IF NOT EXISTS projekt3_gruppe6_db;

USE projekt3_gruppe6_db;

CREATE TABLE Customer (
                          customer_id INT AUTO_INCREMENT PRIMARY KEY,
                          first_name VARCHAR(50) NOT NULL,
                          last_name VARCHAR(50) NOT NULL,
                          email VARCHAR(100) UNIQUE NOT NULL,
                          phone_number INT NOt NULL
);

CREATE TABLE Employee (
                          employee_id INT AUTO_INCREMENT PRIMARY KEY,
                          username VARCHAR(50) UNIQUE NOT NULL,
                          password VARCHAR(50) NOT NULL,
                          role ENUM ("DATAREGISTRERING", "SKADE_OG_UDBEDRING", "FORRETNINGSUDVIKLING") NOT NULL
);

CREATE TABLE Location (
                          location_id INT AUTO_INCREMENT PRIMARY KEY,
                          city VARCHAR(100) NOT NULL,
                          street_name VARCHAR(100) NOT NULL,
                          street_number VARCHAR(20) NOT NULL
);

CREATE TABLE Car(
                    car_id INT AUTO_INCREMENT PRIMARY KEY,
                    license_plate VARCHAR(20) UNIQUE NOT NULL,
                    vehicle_number VARCHAR(50) UNIQUE NOT NULL,
                    brand VARCHAR(50) NOT NULL,
                    model VARCHAR(50) NOT NULL,
                    fuel_type ENUM("Benzin", "Diesel", "El", "Hybrid") NOT NULL,
                    transmission ENUM("Automat", "Manuel") NOT NULL,
                    status ENUM("Lejet", "Ledig", "I værksted") NOT NULL
);

CREATE TABLE Rental_agreement (
                                  rental_agreement_id INT AUTO_INCREMENT PRIMARY KEY,
                                  employee_id INT NOT NULL,
                                  car_id INT NOT NULL,
                                  customer_id INT NOT NULL,
                                  pickup_location_id INT NOT NULL,
                                  return_location_id INT NOT NULL,
                                  subscription_type VARCHAR(50) NOT NULL,
                                  price DECIMAL(10,2) NOT NULL,
                                  start_date DATE NOT NULL,
                                  end_date DATE NOT NULL,

                                  FOREIGN KEY (employee_id)
                                      REFERENCES Employee(employee_id),

                                  FOREIGN KEY (car_id)
                                      REFERENCES Car(car_id),

                                  FOREIGN KEY (customer_id)
                                      REFERENCES Customer(customer_id),

                                  FOREIGN KEY (pickup_location_id)
                                      REFERENCES Location(location_id),

                                  FOREIGN KEY (return_location_id)
                                      REFERENCES Location(location_id)
);

CREATE TABLE Damage_report(
                              damage_report_id INT AUTO_INCREMENT PRIMARY KEY,
                              rental_agreement_id INT NOT NULL UNIQUE,
                              report_date DATE NOT NULL,
                              employee_id INT NOT NULL,

                              FOREIGN KEY (rental_agreement_id)
                                  REFERENCES Rental_agreement(rental_agreement_id)

                                  FOREIGN KEY (employee_id)
                                  REFERENCES Employee(employee_id)
);

CREATE TABLE Damage(
                       damage_id INT AUTO_INCREMENT PRIMARY KEY,
                       description VARCHAR(255) NOT NULL,
                       price DECIMAL(10,2) NOT NULL,
                       damage_report_id INT NOT NULL,

                       FOREIGN KEY (damage_report_id)
                           REFERENCES Damage_report(damage_report_id)

);


