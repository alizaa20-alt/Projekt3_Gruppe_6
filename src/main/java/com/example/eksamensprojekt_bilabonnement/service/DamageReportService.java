package com.example.eksamensprojekt_bilabonnement.service;

import com.example.eksamensprojekt_bilabonnement.model.Damage;
import com.example.eksamensprojekt_bilabonnement.model.DamageReport;
import com.example.eksamensprojekt_bilabonnement.model.RentalAgreement;
import com.example.eksamensprojekt_bilabonnement.repository.DamageReportRepository;
import com.example.eksamensprojekt_bilabonnement.repository.DamageRepository;
import com.example.eksamensprojekt_bilabonnement.repository.RentalAgreementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Service
public class DamageReportService {

    @Autowired
    DamageReportRepository damageReportRepository;

    @Autowired
    RentalAgreementRepository rentalAgreementRepository;

    @Autowired
    DamageRepository damageRepository;

    public ArrayList<RentalAgreement> getExpiredAgreementsWithoutReports() {

        ArrayList<RentalAgreement> rentalAgreements = rentalAgreementRepository.getAllRentalAgreements();
        ArrayList<DamageReport> damageReports = damageReportRepository.getAllDamageRepports();
        ArrayList<RentalAgreement> expiredAgreementsWithoutReports = new ArrayList<>();

        for (RentalAgreement agreement : rentalAgreements) {

            if (!agreement.getEndDate().isAfter(LocalDate.now())) {
                boolean hasDamageReport = false;

                for (DamageReport report : damageReports) {
                    if (report.getRentalAgreementId() == agreement.getId()) {
                        hasDamageReport = true;
                    }
                }

                if (!hasDamageReport) {
                    expiredAgreementsWithoutReports.add(agreement);

                }
            }

        }

        return expiredAgreementsWithoutReports;
    }

    public Double calculateTotalPrice(ArrayList<Double> prices) {
        double totalPrice = 0;

        if (prices != null) {
            for (Double price : prices) {

                if (price != null) {
                    totalPrice = totalPrice + price;
                }
            }
        }

        return totalPrice;
    }

    public void createDamage(ArrayList<String> descriptions, ArrayList<Double> prices, DamageReport report) {
        int damageReportId = damageReportRepository.createDamageReport(report);

        if (prices != null && descriptions != null) {

            for (int i = 0; i < descriptions.size(); i++) {

                String description = descriptions.get(i);
                Double price = prices.get(i);

                if (description != null && !description.isBlank() && price != null) {
                    Damage damage = new Damage();
                    damage.setDamageReportId(damageReportId);
                    damage.setDescription(description);
                    damage.setPrice(price);
                    damageRepository.createDamage(damage);
                }

            }

        }
    }
}
