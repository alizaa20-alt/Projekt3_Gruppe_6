package com.example.eksamensprojekt_bilabonnement.controller;

import com.example.eksamensprojekt_bilabonnement.model.RentalAgreement;
import com.example.eksamensprojekt_bilabonnement.service.RentalAgreementService;
import org.springframework.ui.Model;
import com.example.eksamensprojekt_bilabonnement.model.DashboardStats;
import com.example.eksamensprojekt_bilabonnement.model.Employee;
import com.example.eksamensprojekt_bilabonnement.model.Role;
import com.example.eksamensprojekt_bilabonnement.repository.RentalAgreementRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;

@Controller
public class BusinessDeveloperController {

    @Autowired
    private RentalAgreementService rentalAgreementService;

    @GetMapping("/businessDeveloper")
    public String showBusinessDeveloper(HttpSession session, Model model) {
        Employee employee = (Employee) session.getAttribute("employee");

        if (employee == null || employee.getRole() != Role.BUSINESS_DEVELOPMENT) {
            return "redirect:/getLogin";
        }

        ArrayList<RentalAgreement> activeAgreements = rentalAgreementService.getActiveRentalAgreements();

        int numberOfActiveCars = activeAgreements.size();

        double totalPrice = 0;

        for (RentalAgreement agreement : activeAgreements) {
            totalPrice = totalPrice + agreement.getPrice();
        }

        model.addAttribute("numberOfActiveCars", numberOfActiveCars);
        model.addAttribute("totalPrice", totalPrice);
        model.addAttribute("activeAgreements", activeAgreements);

        return "businessDeveloper";
    }
}
