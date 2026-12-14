package com.example.eksamensprojekt_bilabonnement.service;

import com.example.eksamensprojekt_bilabonnement.model.Car;
import com.example.eksamensprojekt_bilabonnement.repository.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class CarService {

    @Autowired
    CarRepository carRepository;

    public Map<String, String> validateCar(Car car) {
        Map<String, String> errors = new HashMap<>();

        if (car.getVehicleNumber() == null ||
                !car.getVehicleNumber().matches("[0-9]{4}")) {
                errors.put("vehicleNumber", "Vognnummer skal indeholde præcis 4 cifre.");
        }

        //Denne if betingelse sikrer sig, at en nummerplade indeholder to bogstaver og fem tal.
        if (car.getLicensePlate() == null || !car.getLicensePlate().matches("[A-Z]{2}[0-9]{5}")) {
            errors.put("licensePlate", "Nummerpladen skal bestå af 2 bogstaver og 5 tal.");
        }

        if (car.getBrand() == null || car.getBrand().length() > 50) {
            errors.put("brand", "Mærke må maksimalt indeholde 50 tegn.");
        }

        if (car.getModel() == null || car.getModel().length() > 50) {
            errors.put("model", "Model må maksimalt indeholde 50 tegn.");
        }

        //Denne if betingelse tjekker om nummerpladen eller
        // vognnummer allerede bruges af en anden bil i databasen.
        if (carRepository.carExists(car.getLicensePlate(), car.getVehicleNumber(), car.getId())) {
            errors.put("licensePlate", "Nummerplade eller vognnummer er allerede i brug.");
        }

        return errors;
    }
}