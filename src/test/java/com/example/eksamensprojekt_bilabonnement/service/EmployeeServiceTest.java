package com.example.eksamensprojekt_bilabonnement.service;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class EmployeeServiceTest {
    //Test af exception flow af medarbejders brugernavn og adgangskode
    @Test
    void validateLoginWithOver20Characters() {

        //Arrange
        EmployeeService employeeService = new EmployeeService();

        String username = "Dataregistrering12345";
        String password = "TestAfKodeDataregistrering";

        //Act
        Map<String, String> errors = employeeService.validateLogin(username, password);

        //Assert
        assertEquals("Brugernavn må maksimalt indeholde 20 tegn.", errors.get("username"));
        assertEquals("Adgangskode må maksimalt indeholde 20 tegn.", errors.get("password"));

    }

    //Test af happy flow
    @Test
    void validateLoginWithValidUsernameAndPassword() {
        //Arrange
        EmployeeService employeeService = new EmployeeService();

        String username = "Dataregistrering";
        String password = "Test123";

        //Act
        Map<String, String> errors = employeeService.validateLogin(username, password);

        //Arrange
        assertEquals(0, errors.size());

    }

}
