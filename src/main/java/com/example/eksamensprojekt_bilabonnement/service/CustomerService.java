package com.example.eksamensprojekt_bilabonnement.service;

import com.example.eksamensprojekt_bilabonnement.model.Customer;
import com.example.eksamensprojekt_bilabonnement.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class CustomerService {

    @Autowired
    CustomerRepository customerRepository;

    //Denne metode validere, om oplysningerne indtastes korrekt ud fra det, der er gyldigt.
    public Map<String, String> validateCustomer(Customer customer) {
        Map<String, String> errors = new HashMap<>();

        if (customer.getFirstName() == null ||
            customer.getFirstName().trim().isEmpty()) {
            errors.put("firstName", "Fornavn skal udfyldees.");
        }

        if (customer.getLastName() == null ||
                customer.getLastName().trim().isEmpty()) {
            errors.put("lastName", "Efternavn skal udfyldees.");
        }

        if (customer.getEmail() == null || customer.getEmail().trim().isEmpty()) {
            errors.put("email", "Email skal udfyldes.");
        } else if(customerRepository.emailExists(customer.getEmail(), customer.getId())) {
            errors.put("email", "Denne email er allerede registreret");
        }

        //Et nummer må maksimum være 8 cifre.
        if (customer.getPhoneNumber() == null || customer.getPhoneNumber().trim().isEmpty()) {
            errors.put("phoneNumber", "Telefonnummer skal udfyldes");
        } else if (!customer.getPhoneNumber().matches("[0-9]{8}")) {
            errors.put("phoneNumber", "Telefonnummer skal være præcis 8 cifre");
        }

        return errors;
    }
}
