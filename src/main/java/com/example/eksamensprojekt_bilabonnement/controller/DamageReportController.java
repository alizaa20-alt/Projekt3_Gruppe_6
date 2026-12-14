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

    @Autowired
    EmployeeRepository employeeRepository;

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

        RentalAgreement agreement = rentalAgreementRepository.getRentalAgreementById(rentalAgreementId);

        if (agreement.getId() == 0 || agreement.getEndDate() == null || agreement.getEndDate().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Lejeaftalen er ikke afsluttet."
            );
        }

        double totalPrice = damageReportService.calculateTotalPrice(descriptions, prices);

        DamageReport report = new DamageReport();
        report.setRentalAgreementId(rentalAgreementId);
        report.setEmployeeId(employee.getId());
        report.setReportDate(LocalDate.now());
        report.setTotalPrice(totalPrice);

        damageReportService.createDamage(descriptions, prices, report);

        if (descriptions != null && !descriptions.isEmpty()
                && descriptions.get(0) != null && !descriptions.get(0).isBlank()) {

            carRepository.updateCarStatus(agreement.getCarId(), Status.Værksted);

        }else {
            carRepository.updateCarStatus(agreement.getCarId(), Status.Ledig);
        }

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

    @GetMapping("/viewDamageReport")
    public String viewRentalAgreement(@RequestParam("id") int id, Model model, HttpSession session) {
        Employee employee = (Employee) session.getAttribute("employee");

        if (employee == null) {
            return "redirect:/getLogin";
        }

        if (employee.getRole() != Role.DAMAGE_REPAIR) {
            return "redirect:/getLogin";
        }

        DamageReport damageReport =
                damageReportRepository.getDamageReportById(id);
        ArrayList<Damage> damages =
                damageRepository.getDamagesByDamageReportId(id);
        Employee createdBy =
                employeeRepository.getEmployeeById(damageReport.getEmployeeId());
        RentalAgreement agreement =
                rentalAgreementRepository.getRentalAgreementById(damageReport.getRentalAgreementId());
        Car car = carRepository.getCarById(agreement.getCarId());

        model.addAttribute("damageReport", damageReport);
        model.addAttribute("damages", damages);
        model.addAttribute("createdBy", createdBy);
        model.addAttribute("car", car);


        return "viewDamageReport";
    }

    @GetMapping("/carsInWorkShop")
    public String showCarsInWorkShop(Model model, HttpSession session) {
        Employee employee = (Employee) session.getAttribute("employee");

        if (employee == null) {
            return "redirect:/getLogin";
        }

        if (employee.getRole() != Role.DAMAGE_REPAIR) {
            return "redirect:/getLogin";
        }

        ArrayList<Car> carsInWorkShop = carRepository.getCarsInWorkShop();
        model.addAttribute("carsInWorkShop", carsInWorkShop);

        return "carsInWorkShop";
    }

    @PostMapping("/markCarAsRepaired")
    public String markCarAsRepaired(@RequestParam("carId") int carId,
                                    HttpSession session) {

        Employee employee = (Employee) session.getAttribute("employee");

        if (employee == null) {
            return "redirect:/getLogin";
        }

        if (employee.getRole() != Role.DAMAGE_REPAIR) {
            return "redirect:/getLogin";
        }

        carRepository.updateCarStatus(carId, Status.Ledig);

        return "redirect:/carsInWorkShop";
    }

    @GetMapping("/editDamageReport")
    public String showEditDamage(@RequestParam("id") int damageReportId, Model model, HttpSession session) {
        Employee employee = (Employee) session.getAttribute("employee");

        if (employee == null) {
            return "redirect:/getLogin";
        }

        if (employee.getRole() != Role.DAMAGE_REPAIR) {
            return "redirect:/getLogin";
        }

        ArrayList<Damage> damages =
                damageRepository.getDamagesByDamageReportId(damageReportId);

        DamageReport damageReport =
                damageReportRepository.getDamageReportById(damageReportId);

        RentalAgreement agreement=
                rentalAgreementRepository.getRentalAgreementById(damageReport.getRentalAgreementId());

        Car car = carRepository.getCarById(agreement.getCarId());

        Customer customer =
                customerRepository.getCustomerById(agreement.getCustomerId());


        model.addAttribute("damages", damages);
        model.addAttribute("damageReport", damageReport);
        model.addAttribute("agreement", agreement);
        model.addAttribute("car", car);
        model.addAttribute("customer", customer);

        return "editDamageReport";
    }

    @PostMapping("/editDamageReport")
    public String editDamageReport(@RequestParam int damageReportId,
                                   @RequestParam ArrayList<Integer> damageIds,
                                   @RequestParam ArrayList<String> descriptions,
                                   @RequestParam ArrayList<Double> prices,
                                   HttpSession session) {

        Employee employee = (Employee) session.getAttribute("employee");

        if (employee == null) {
            return "redirect:/getLogin";
        }

        if (employee.getRole() != Role.DAMAGE_REPAIR) {
            return "redirect:/getLogin";
        }

        double totalPrice =
                damageReportService.calculateTotalPrice(descriptions, prices);

        damageReportService.editDamageReport(
                damageReportId, damageIds, descriptions, prices);

        DamageReport report =
                damageReportRepository.getDamageReportById(damageReportId);
        report.setTotalPrice(totalPrice);

        damageReportRepository.updateDamageReport(report);

        return "redirect:/viewDamageReport?id=" + damageReportId;
    }
}