package com.example.eksamensprojekt_bilabonnement.controller;

import com.example.eksamensprojekt_bilabonnement.model.*;
import com.example.eksamensprojekt_bilabonnement.repository.CustomerRepository;
import com.example.eksamensprojekt_bilabonnement.service.CustomerService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@Controller
public class CustomerController {

    @Autowired
    CustomerRepository customerRepository;

    @Autowired
    CustomerService customerService;

    @GetMapping("/customers")
    public String showCustomers(Model model, HttpSession session) {
        //
        Employee employee = (Employee) session.getAttribute("employee");

        if (employee == null) {
            return "redirect:/getLogin";
        }

        if (employee.getRole() != Role.DATA_ENTRY) {
            return "redirect:/getLogin";
        }

        model.addAttribute("customers", customerRepository.getAllCustomers());

        return "customers";
    }

    @GetMapping("/createCustomer")
    public String showCreateCustomer(Model model, HttpSession session) {
        Employee employee = (Employee) session.getAttribute("employee");

        if (employee == null) {
            return "redirect:/getLogin";
        }

        if (employee.getRole() != Role.DATA_ENTRY) {
            return "redirect:/getLogin";
        }

        model.addAttribute("customer", new Customer());

        return "createCustomer";
    }

    @PostMapping("/createCustomer")
    public String createCustomer(@ModelAttribute Customer customer, Model model, HttpSession session) {
        Employee employee = (Employee) session.getAttribute("employee");

        if (employee == null) {
            return "redirect:/getLogin";
        }

        if (employee.getRole() != Role.DATA_ENTRY) {
            return "redirect:/getLogin";
        }

        Map<String, String> errors = customerService.validateCustomer(customer);

        if (!errors.isEmpty()) {
            model.addAttribute("errors", errors);
            model.addAttribute("customer", customer);
            return "createCustomer";
        }

        customerRepository.createCustomer(customer);

        return "redirect:/customers";
    }

    @GetMapping("/editCustomer")
    public String showEditCar(@RequestParam("id") int id, Model model, HttpSession session) {
        Employee employee = (Employee) session.getAttribute("employee");

        if (employee == null) {
            return "redirect:/getLogin";
        }

        if (employee.getRole() != Role.DATA_ENTRY) {
            return "redirect:/getLogin";
        }

        Customer customer = customerRepository.getCustomerById(id);

        model.addAttribute("customer", customer);

        return "editCustomer";
    }

    @PostMapping("/editCustomer")
    public String editCustomer(@ModelAttribute Customer customer, Model model, HttpSession session) {
        Employee employee = (Employee) session.getAttribute("employee");

        if (employee == null) {
            return "redirect:/getLogin";
        }

        if (employee.getRole() != Role.DATA_ENTRY) {
            return "redirect:/getLogin";
        }

        Map<String, String> errors = customerService.validateCustomer(customer);

        //Hvis der er fejl, sendes de til HTML, så brugeren kan se fejlene.
        //Redigeringssiden vises igen med de indtastede oplysninger.
        if (!errors.isEmpty()) {
            model.addAttribute("errors", errors);
            model.addAttribute("customer", customer);
            return "editCustomer";
        }

        customerRepository.editCustomer(customer);

        return "redirect:customers";
    }

}
