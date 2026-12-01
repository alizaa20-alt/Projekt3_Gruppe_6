package com.example.eksamensprojekt_bilabonnement.controller;

import com.example.eksamensprojekt_bilabonnement.model.Employee;
import com.example.eksamensprojekt_bilabonnement.model.Role;
import com.example.eksamensprojekt_bilabonnement.repository.EmployeeRepository;
import com.example.eksamensprojekt_bilabonnement.service.EmployeeService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@Controller
public class LoginController {

    @Autowired
    EmployeeRepository employeeRepository;

    @Autowired
    EmployeeService employeeService;

    @GetMapping("/getLogin")
    public String showLogin() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam("username") String username,
                        @RequestParam("password") String password,
                        HttpSession session, Model model) {

        Map<String, String> errors = employeeService.validateLogin(username, password);

        if (!errors.isEmpty()) {
            model.addAttribute("errors", errors);
            return "login";
        }

        Employee employee = employeeRepository.login(username, password);

        if (employee == null) {
            model.addAttribute("error", "Forkert brugernavn eller adgangskode");
            return "login";
        }

        session.setAttribute("employee", employee);

        if (employee.getRole() == Role.DATAREGISTRERING) {
            return "redirect:/dataregistrering";
        }

        if (employee.getRole() == Role.SKADE_OG_UDBEDRING) {
            return "redirect:/skade_og_udbedring";
        }

        if (employee.getRole() == Role.FORRETNINGSUDVIKLING) {
            return "redirect:/forretningsudvikling";
        }

        session.invalidate();
        return "redirect:/login";

    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";

    }

}
