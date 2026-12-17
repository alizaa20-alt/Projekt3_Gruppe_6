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

    @GetMapping("/")
    public String redirectLogin(){
        return"redirect:/getLogin";
    }

    @GetMapping("/getLogin")
    public String showLogin() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam("username") String username,
                        @RequestParam("password") String password,
                        HttpSession session, Model model) {

        //Session bruges til at gemme oplysninger om brugeren,
        //mens brugeren er logget ind på hjemmesiden.

        Map<String, String> errors = employeeService.validateLogin(username, password);

        if (!errors.isEmpty()) {
            model.addAttribute("errors", errors);
            return "login";
        }

        Employee employee = employeeRepository.login(username, password);

        if (employee == null) {
            model.addAttribute("error", "Forkert brugernavn eller adgangskode");
            return "redirect:/getLogin";
        }

        session.setAttribute("employee", employee);
        //Denne gemmer medarbejder objektet i sessionen under navnet employee,
        //Dette gør, at man senere kan hente objektet og kontrollere, hvem medarbejderen er.

        if (employee.getRole() == Role.DATA_ENTRY) {
            return "redirect:/rentalAgreements";
        }

        if (employee.getRole() == Role.DAMAGE_REPAIR) {
            return "redirect:/damageReports";
        }

        if (employee.getRole() == Role.BUSINESS_DEVELOPMENT) {
            return "redirect:/businessDeveloper";
        }

        session.invalidate();
        return "redirect:/getLogin";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/getLogin";

    }
}