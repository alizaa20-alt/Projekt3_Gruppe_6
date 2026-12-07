package com.example.eksamensprojekt_bilabonnement.controller;

import com.example.eksamensprojekt_bilabonnement.model.*;
import com.example.eksamensprojekt_bilabonnement.repository.*;
import com.example.eksamensprojekt_bilabonnement.service.DamageReportService;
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
public class DamageReportController {

    @Autowired
    DamageReportRepository damageReportRepository;

    @Autowired
    RentalAgreementRepository rentalAgreementRepository;

    @Autowired
    DamageReportService damageReportService;

    @Autowired
    CarRepository carRepository;

    @Autowired
    CustomerRepository customerRepository;

    @Autowired
    DamageRepository damageRepository;

    @GetMapping("/getCreateDamageReport")
    public String showCreateDamageReport(@RequestParam("rentalAgreementId") int rentalAgreementId, Model model, HttpSession session) {
        Employee employee = (Employee) session.getAttribute("employee");

        if (employee == null) {
            return "redirect:/getLogin";
        }

        if (employee.getRole() != Role.DAMAGE_REPAIR) {
            return "redirect:/getLogin";
        }

        RentalAgreement agreement = rentalAgreementRepository.getRentalAgreementById(rentalAgreementId);
        Car car = carRepository.getCarById(agreement.getCarId());
        Customer customer = customerRepository.getCustomerById(agreement.getCustomerId());


        model.addAttribute("agreement", agreement);
        model.addAttribute("damageReport", new DamageReport());
        model.addAttribute("car", car);
        model.addAttribute("customer", customer);
        model.addAttribute("today", LocalDate.now());

        return "createDamageReport";
    }

    @PostMapping("/createDamageReport")
    public String createDamageReport(@RequestParam int rentalAgreementId,
                                     @RequestParam(required = false) ArrayList<String> descriptions,
                                     @RequestParam(required = false) ArrayList<Double> prices,
                                     HttpSession session) {
        Employee employee = (Employee) session.getAttribute("employee");

        if (employee == null) {
            return "redirect:/getLogin";
        }

        if (employee.getRole() != Role.DAMAGE_REPAIR) {
            return "redirect:/getLogin";
        }

        DamageReport report = new DamageReport();
        report.setRentalAgreementId(rentalAgreementId);
        report.setEmployeeId(employee.getId());
        report.setReportDate(LocalDate.now());

        Double totalPrice = damageReportService.calculateTotalPrice(prices);
        report.setTotalPrice(totalPrice);

        damageReportService.createDamage(descriptions, prices, report);

        RentalAgreement agreement = rentalAgreementRepository.getRentalAgreementById(report.getRentalAgreementId());
        carRepository.updateCarStatus(agreement.getCarId(), Status.Ledig);

        return "redirect:/damageReports";
    }

    @GetMapping("/damageReports")
    public String showDamageReports(Model model,HttpSession session) {
        Employee employee = (Employee) session.getAttribute("employee");

        if (employee == null) {
            return "redirect:/getLogin";
        }

        if (employee.getRole() != Role.DAMAGE_REPAIR) {
            return "redirect:/getLogin";
        }

        ArrayList<RentalAgreement> expiredAgreementsWithoutReports = damageReportService.getExpiredAgreementsWithoutReports();
        ArrayList<DamageReport> damageReports = damageReportRepository.getAllDamageRepports();

        model.addAttribute("expiredAgreements", expiredAgreementsWithoutReports);
        model.addAttribute("damageReports", damageReports);


        return "damageReports";
    }
}