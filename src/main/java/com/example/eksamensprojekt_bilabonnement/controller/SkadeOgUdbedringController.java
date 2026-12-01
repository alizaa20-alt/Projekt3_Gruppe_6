package com.example.eksamensprojekt_bilabonnement.controller;

import com.example.eksamensprojekt_bilabonnement.model.Employee;
import com.example.eksamensprojekt_bilabonnement.model.Role;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SkadeOgUdbedringController {

    @GetMapping("/skade_og_udbedring")
    public String showSkadeOgUdbedring(HttpSession session) {

        Employee employee = (Employee) session.getAttribute("employee");

        if (employee == null) {
            return "redirect:login";
        }

        if (employee.getRole() != Role.SKADE_OG_UDBEDRING) {
            return "redirect:login";
        }

        return "skade_og_udbedring";
    }
}
