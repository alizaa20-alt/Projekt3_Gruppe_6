package com.example.eksamensprojekt_bilabonnement.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class EmployeeService {

    public Map<String, String> validateLogin (String username, String password) {

        Map<String, String> errors = new HashMap<>();

        if (username == null || username.isBlank()) {
            errors.put("username", "Du skal udfylde brugernavn.");

        } else if(username.length() > 50 || username.length() < 5) {
            errors.put("username", "Brugernavn må maksimalt indeholde 50 tegn og minimum 8 tegn.");
        }

        if (password == null || password.isBlank()) {
            errors.put("password", "Du skal udfylde adgangskode.");

        }else if(password.length() > 50 || password.length() < 5) {
            errors.put("password", "Adgangskode må makismalt indeholde 50 tegn og minimum 8 tegn.");
        }

        return errors;
    }
}
