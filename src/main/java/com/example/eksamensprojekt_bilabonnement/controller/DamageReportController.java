package com.example.eksamensprojekt_bilabonnement.controller;

import com.example.eksamensprojekt_bilabonnement.model.*;
import com.example.eksamensprojekt_bilabonnement.repository.CarRepository;
import com.example.eksamensprojekt_bilabonnement.repository.DamageReportRepository;
import com.example.eksamensprojekt_bilabonnement.repository.RentalAgreementRepository;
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

        model.addAttribute("agreement", agreement);
        model.addAttribute("damageReport", new DamageReport());

        return "createDamageReport";
    }

    @PostMapping("/createDamageReport")
    public String createDamageReport(@RequestParam int rentalAgreementId, HttpSession session) {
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

        System.out.println("Valgt lejeaftale ID: " + report.getRentalAgreementId());

        System.out.println("Valgt ID: " + report.getRentalAgreementId());
        damageReportRepository.createDamageReport(report);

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

