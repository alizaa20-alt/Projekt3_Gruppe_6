package com.example.eksamensprojekt_bilabonnement.controller;

import com.example.eksamensprojekt_bilabonnement.model.Employee;
import com.example.eksamensprojekt_bilabonnement.model.Role;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ForretningsudviklingController {

    @GetMapping("/forretningsudvikling")
    public String showForretningsudvikling(HttpSession session) {
        Employee employee = (Employee) session.getAttribute("employee");

        if (employee == null) {
            return "redirect:login";
        }

        if (employee.getRole() != Role.FORRETNINGSUDVIKLING) {
            return "redirect:login";
        }

        return "forretningsudvikling";
    }
}
