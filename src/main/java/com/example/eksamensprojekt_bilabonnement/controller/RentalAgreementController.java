package com.example.eksamensprojekt_bilabonnement.controller;

import com.example.eksamensprojekt_bilabonnement.model.*;
import com.example.eksamensprojekt_bilabonnement.repository.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.ArrayList;

@Controller
public class RentalAgreementController {

    @Autowired
    RentalAgreementRepository rentalAgreementRepository;

    @Autowired
    CarRepository carRepository;

    @Autowired
    CustomerRepository customerRepository;

    @Autowired
    LocationRepository locationRepository;

    @Autowired
    EmployeeRepository employeeRepository;

    @GetMapping("/getCreateForm")
    public String showCreateForm(Model model, HttpSession session) {
        Employee employee = (Employee) session.getAttribute("employee");

        if (employee == null) {
            return "redirect:/getLogin";
        }

        if (employee.getRole() != Role.DATA_ENTRY) {
            return "redirect:/getLogin";
        }

        model.addAttribute("agreement", new RentalAgreement());
        model.addAttribute("cars", carRepository.getAllAvailableCars());
        model.addAttribute("customers", customerRepository.getAllCustomers());
        model.addAttribute("locations", locationRepository.getAllLocations());
        model.addAttribute("subscriptionTypes", SubscriptionType.values());

        return "createRentalAgreement";
    }

    @PostMapping("/createAgreement")
    public String createAgreement(@ModelAttribute RentalAgreement agreement, HttpSession session) {
        Employee employee = (Employee) session.getAttribute("employee");

        if (employee == null) {
            return "redirect:getLogin";
        }

        if (employee.getRole() != Role.DATA_ENTRY) {
            return "redirect:/getLogin";
        }

        agreement.setEmployeeId(employee.getId());

        SubscriptionType type = agreement.getSubscriptionType();

        LocalDate endDate = agreement.getStartDate().plusMonths(type.getDurationMonths());
        agreement.setEndDate(endDate);
        agreement.setPrice(type.getMonthlyPrice());

        rentalAgreementRepository.createRentalAgreement(agreement);
        carRepository.updateCarStatus(agreement.getCarId(), Status.Lejet);

        return "redirect:/rentalAgreements";

    }

    @GetMapping("/rentalAgreements")
    public String showRentalAgreements(Model model, HttpSession session) {
        Employee employee = (Employee) session.getAttribute("employee");

        if (employee == null) {
            return "redirect:getLogin";
        }

        if (employee.getRole() != Role.DATA_ENTRY) {
            return "redirect:/getLogin";
        }
        model.addAttribute("rentalAgreements", rentalAgreementRepository.getAllRentalAgreements());

        return "dataEntry";
    }


    @GetMapping("/viewRentalAgreement")
    public String viewRentalAgreement(@RequestParam("id") int id, Model model, HttpSession session) {
        Employee employee = (Employee) session.getAttribute("employee");

        if (employee == null) {
            return "redirect:/getLogin";
        }

        if (employee.getRole() != Role.DATA_ENTRY) {
            return "redirect:/getLogin";
        }

        RentalAgreement rentalAgreement = rentalAgreementRepository.getRentalAgreementById(id);

        Employee createdBy = employeeRepository.getEmployeeById(rentalAgreement.getEmployeeId());
        Customer customer = customerRepository.getCustomerById(rentalAgreement.getCustomerId());
        Car car = carRepository.getCarById(rentalAgreement.getCarId());
        Location pickupLocation = locationRepository.getLocationById(rentalAgreement.getPickupLocationId());
        Location returnLocation = locationRepository.getLocationById(rentalAgreement.getReturnLocationId());

        model.addAttribute("agreement", rentalAgreement);
        model.addAttribute("createdBy", createdBy);
        model.addAttribute("customer", customer);
        model.addAttribute("car", car);
        model.addAttribute("pickupLocation", pickupLocation);
        model.addAttribute("returnLocation", returnLocation);

        return "viewRentalAgreement";
    }

    @GetMapping("/editAgreement")
    public String showEditAgreement(@RequestParam("id") int id, Model model, HttpSession session) {
        Employee employee = (Employee) session.getAttribute("employee");
        // Her hentes medarbejder objektet fra sessionen.

        //Kontrollere om en medarbejder er logget ind.
        if (employee == null) {
            return "redirect:/getLogin";
        }

        //Her kontrolleres det, om medarbejderen er fra dataregistrering.
        if (employee.getRole() != Role.DATA_ENTRY) {
            return "redirect:/getLogin";
        }

        RentalAgreement agreement = rentalAgreementRepository.getRentalAgreementById(id);

        if (agreement == null || agreement.getId() == 0) {
            return "redirect:/dataregistrering";
        }

        ArrayList<Car> cars = carRepository.getAllAvailableCars();
        Car currentCar = carRepository.getCarById(agreement.getCarId());

        //Når en aftale redigeres, skal den bil der allerede er valgt
        //også vises som en valgmulighed, selvom den er lejet.
        if (!cars.contains(currentCar)) {
            cars.add(currentCar);
        }

        model.addAttribute("agreement", agreement);
        model.addAttribute("cars", cars);
        model.addAttribute("customers", customerRepository.getAllCustomers());
        model.addAttribute("locations", locationRepository.getAllLocations());
        model.addAttribute("subscriptionTypes", SubscriptionType.values());

        return "editAgreement";
    }

    @PostMapping("/editAgreement")
    public String editAgreement(@ModelAttribute RentalAgreement agreement, HttpSession session) {
        Employee employee = (Employee) session.getAttribute("employee");

        if (employee == null) {
            return "redirect:/getLogin";
        }

        if (employee.getRole() != Role.DATA_ENTRY) {
            return "redirect:/getLogin";
        }

        RentalAgreement oldAgreement = rentalAgreementRepository.getRentalAgreementById(agreement.getId());

        if (oldAgreement == null || oldAgreement.getId() == 0) {
            return("redirect:/dataEntry");
        }

        SubscriptionType type = agreement.getSubscriptionType();
        LocalDate endDate = agreement.getStartDate().plusMonths(type.getDurationMonths());
        agreement.setEndDate(endDate);
        agreement.setPrice(type.getMonthlyPrice());
        rentalAgreementRepository.editAgreement(agreement);

        //Hvis den redigerede lejeaftale får en anden bil end tidligere,
        //sættes den gamle bil  til ledig og den nye bil sættes lejet.
        if(oldAgreement.getCarId() != agreement.getCarId()){
            carRepository.updateCarStatus(oldAgreement.getCarId(), Status.Ledig);
            carRepository.updateCarStatus(agreement.getCarId(), Status.Lejet);
        }

        return"redirect:/viewRentalAgreement?id=" + agreement.getId();
    }
}