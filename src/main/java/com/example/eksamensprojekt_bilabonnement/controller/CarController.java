package com.example.eksamensprojekt_bilabonnement.controller;

import com.example.eksamensprojekt_bilabonnement.model.*;
import com.example.eksamensprojekt_bilabonnement.repository.CarRepository;
import com.example.eksamensprojekt_bilabonnement.service.CarService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.Map;

@Controller
public class CarController {

    @Autowired
    CarRepository carRepository;

    @Autowired
    CarService carService;

    @GetMapping("cars")
    public String showCars(Model model, HttpSession session) {
        Employee employee = (Employee) session.getAttribute("employee");

        if (employee == null) {
            return "redirect:/getLogin";
        }

        ArrayList<Car> cars = carRepository.getAllCars();
        model.addAttribute("cars", cars);
        model.addAttribute("role", employee.getRole());

        return "cars";
    }

    @GetMapping("/createCar")
    public String showCreateCar(Model model,HttpSession session) {
        Employee employee = (Employee) session.getAttribute("employee");

        if (employee == null) {
            return "redirect:/getLogin";
        }

        if (employee.getRole() != Role.DATA_ENTRY) {
            return "redirect:/cars";
        }

        model.addAttribute("car", new Car());
        model.addAttribute("fuelTypes", FuelType.values());
        model.addAttribute("transmissions", Transmission.values());

        return "createCar";
    }

    @PostMapping("/createCar")
    public String createCar(@ModelAttribute Car car,HttpSession session, Model model) {

        Employee employee = (Employee) session.getAttribute("employee");

        if (employee == null) {
            return "redirect:/getLogin";
        }

        if (employee.getRole() != Role.DATA_ENTRY) {
            return "redirect:/cars";
        }

        Map<String, String> errors = carService.validateCar(car);

        if (!errors.isEmpty()) {
            model.addAttribute("errors", errors);
            model.addAttribute("fuelTypes", FuelType.values());
            model.addAttribute("transmissions", Transmission.values());
            model.addAttribute("car", car);
            return "createCar";
        }


        car.setStatus(Status.Ledig);

        carRepository.createCar(car);

        return "redirect:/cars";
    }

    @GetMapping("/editCar")
    public String showEditCar(@RequestParam("id") int carId, Model model, HttpSession session) {

        Employee employee = (Employee) session.getAttribute("employee");

        if (employee == null) {
            return "redirect:/getLogin";
        }

        if (employee.getRole() != Role.DATA_ENTRY) {
            return "redirect:/cars";
        }

        Car car = carRepository.getCarById(carId);
        model.addAttribute("car", car);
        model.addAttribute("fuelTypes", FuelType.values());
        model.addAttribute("transmissions", Transmission.values());

        return "editCar";
    }

    @PostMapping("/editCar")
    public String editCar(@ModelAttribute Car car, HttpSession session, Model model) {
        Employee employee = (Employee) session.getAttribute("employee");

        if (employee == null) {
            return "redirect:/getLogin";
        }

        if (employee.getRole() != Role.DATA_ENTRY) {
            return "redirect:/cars";
        }

        Map<String, String> errors = carService.validateCar(car);
        //Hvis der er fejl, sendes de til HTML, så de kan fremvises for brugeren.
        //Redigeringssiden vises igen med de oplysninger man indtastede og
        // de valgmuligheder man har for brændstof og gear.

        if (!errors.isEmpty()) {
            model.addAttribute("errors", errors);
            model.addAttribute("fuelTypes", FuelType.values());
            model.addAttribute("transmissions", Transmission.values());
            model.addAttribute("car", car);
            return "editCar";
        }

        carRepository.editCar(car);

        return "redirect:/cars";
    }
}
