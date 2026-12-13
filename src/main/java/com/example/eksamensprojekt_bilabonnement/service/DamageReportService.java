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
import java.util.List;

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

    public double calculateTotalPrice(List<String> descriptions, List<Double> prices) {

        if (descriptions == null || prices == null) {
            return 0;
        }

        if (descriptions.size() != prices.size()) {
            throw new IllegalArgumentException("Skadelinjerne er ugyldige.");
        }

        double total = 0;

        for (int i = 0; i < descriptions.size(); i++) {

            String description = descriptions.get(i);
            Double price = prices.get(i);

            if ((description == null || description.isBlank()) && price == null) {
                continue;
            }

            if (description == null || description.isBlank() || price == null || !Double.isFinite(price) || price < 0) {
                throw new IllegalArgumentException("Hver skade skal have en beskrivelse og en gyldig pris.");
            }

            total += price;
        }

        return total;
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

    public void editDamageReport(int damageReportId,
                                 ArrayList<Integer> damageIds,
                                 ArrayList<String> descriptions,
                                 ArrayList<Double> prices) {

        for (int i = 0; i < descriptions.size(); i++) {

            int damageId = damageIds.get(i);
            String description = descriptions.get(i);
            Double price = prices.get(i);

            if ((description == null || description.isBlank()) && damageId > 0) {
                damageRepository.deleteDamage(damageId);
            }

            else if (description != null && !description.isBlank() && price != null) {

                Damage damage = new Damage();

                damage.setDamageReportId(damageReportId);
                damage.setDescription(description);
                damage.setPrice(price);

                System.out.println("Skade ID: " + damageId);
                System.out.println("Beskrivelse: " + description);
                System.out.println("Pris: " + price);

                if (damageId > 0) {

                    damage.setDamageId(damageId);
                    damageRepository.editDamage(damage);

                } else {
                    damageRepository.createDamage(damage);
                }
            }
        }
    }
}
