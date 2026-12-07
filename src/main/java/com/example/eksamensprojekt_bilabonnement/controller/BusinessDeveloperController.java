package com.example.eksamensprojekt_bilabonnement.controller;

import org.springframework.ui.Model;
import com.example.eksamensprojekt_bilabonnement.model.DashboardStats;
import com.example.eksamensprojekt_bilabonnement.model.Employee;
import com.example.eksamensprojekt_bilabonnement.model.Role;
import com.example.eksamensprojekt_bilabonnement.repository.RentalAgreementRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class BusinessDeveloperController {

    @Autowired
    private RentalAgreementRepository rentalAgreementRepository;

    @GetMapping("/businessDeveloper")
    public String showBusinessDeveloper(HttpSession session, Model model) {
        Employee employee = (Employee) session.getAttribute("employee");

        if (employee == null || employee.getRole() != Role.BUSINESS_DEVELOPMENT) {
            return "redirect:/getLogin";
        }

        DashboardStats stats = rentalAgreementRepository.getDashboardStats();

        model.addAttribute("stats", stats);

        return "businessDeveloper";
    }
}
