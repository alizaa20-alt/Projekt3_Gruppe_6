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

        System.out.println("Valgt carId: " + agreement.getCarId());
        System.out.println("Status ændres til: Lejet");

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
}

