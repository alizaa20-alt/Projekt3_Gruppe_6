package com.example.eksamensprojekt_bilabonnement.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class EmployeeService {

    public Map<String, String> validateLogin (String username, String password) {
        //Map bruges til at gemme fejlbeskeder for brugernavn og adgangskode,
        //så controlleren kan vise dem til brugeren.

        Map<String, String> errors = new HashMap<>();

        if (username == null || username.isBlank()) {
            errors.put("username", "Du skal udfylde brugernavn.");

        } else if(username.length() >= 20) {
            errors.put("username", "Brugernavn må maksimalt indeholde 20 tegn.");
        }

        if (password == null || password.isBlank()) {
            errors.put("password", "Du skal udfylde adgangskode.");

        }else if(password.length() >= 20) {
            errors.put("password", "Adgangskode må maksimalt indeholde 20 tegn.");
        }

        return errors;
    }
}
