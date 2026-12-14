package com.example.eksamensprojekt_bilabonnement.service;

import com.example.eksamensprojekt_bilabonnement.model.Damage;
import com.example.eksamensprojekt_bilabonnement.model.DamageReport;
import com.example.eksamensprojekt_bilabonnement.model.RentalAgreement;
import com.example.eksamensprojekt_bilabonnement.model.Status;
import com.example.eksamensprojekt_bilabonnement.repository.CarRepository;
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

    @Autowired
    CarRepository carRepository;

    //Finder alle afsluttede lejeaftaler, som endnu ikke har fået oprettet en skadsrapport.
    // Disse lejeaftaler skal vises på forsiden af skade og udbedring,
    // så de kan få oprettet en skadesrapport.

    public ArrayList<RentalAgreement> getExpiredAgreementsWithoutReports() {

        ArrayList<RentalAgreement> rentalAgreements = rentalAgreementRepository.getAllRentalAgreements();
        ArrayList<DamageReport> damageReports = damageReportRepository.getAllDamageRepports();
        ArrayList<RentalAgreement> expiredAgreementsWithoutReports = new ArrayList<>();

        //Hver aftale løbes igennem for at tjekke, om den er afsluttet
        // og hvis den er afsluttet, tjekkes der om aftalen har en skadesrapport.
        for (RentalAgreement agreement : rentalAgreements) {

            //Hvis en aftales slutdato er i dag eller før dagsdato, antages det til at starte med,
            // at aftalen ikke har en skadesrapport tilknyttet.

            if (!agreement.getEndDate().isAfter(LocalDate.now())) {
                boolean hasDamageReport = false;

                //Men her tjekkes det om en rapport har samme lejeaftale ID som selve aftalen.
                //Hvis rapporten har samme id, så betyder det, at lejeaftalen
                // allerede har en skadesrapport.

                for (DamageReport report : damageReports) {
                    if (report.getRentalAgreementId() == agreement.getId()) {
                        hasDamageReport = true;
                    }
                }

                //Hvis hasDamageReport er true, bliver det til false i paranteset,
                //hvor aftalen ikke tilføjes i listen, men hvis hasDamageReport er false,
                //bliver det til true i paranteset, hvor aftalen tilføjes i listen.
                if (!hasDamageReport) {
                    expiredAgreementsWithoutReports.add(agreement);

                }
            }
        }

        return expiredAgreementsWithoutReports;
    }

    //Denne metode beregner den totale pris af oprettede skader, så den samlede
    // pris kan fremgå på skadesrapporten.
    public double calculateTotalPrice(List<String> descriptions, List<Double> prices) {

        //Hvis der ikke er nogle skader, vil den samlede pris vises som 0 for brugeren.
        if (descriptions == null || prices == null) {
            return 0;
        }

        // Hvis der fx er 3 beskrivelser og 2 indtastede priser, vil dette være ugyldigt.
        if (descriptions.size() != prices.size()) {
            throw new IllegalArgumentException("Skadelinjerne er ugyldige.");
        }

        double total = 0;

        for (int i = 0; i < descriptions.size(); i++) {

            String description = descriptions.get(i);
            Double price = prices.get(i);

            // Hvis en beskrivelse og pris er tom/null, springes rækken over.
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

                //Hvis hver beskrivelse og pris ikke er tom eller null, oprettes en skade
                // og gemmes i databasen.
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

    public void updateCarStatusAfterReport(ArrayList<String> descriptions, RentalAgreement agreement) {

        // Hvis listen med beskrivelser ikke er tom eller null og hvis det første
        // element i listen ikke er tom eller null, ændres bilens status til værksted.
        //ellers ændres bilens status til ledig.
        if (descriptions != null && !descriptions.isEmpty()
                && descriptions.get(0) != null && !descriptions.get(0).isBlank()) {

            carRepository.updateCarStatus(agreement.getCarId(), Status.Værksted);

        }else {
            carRepository.updateCarStatus(agreement.getCarId(), Status.Ledig);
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

            //Hvis en beskrivelse er null eller er tom og den allerede har et id
            //, så betyder det, at en eksisterende skade er blevet slettet.
            if ((description == null || description.isBlank()) && damageId > 0) {
                damageRepository.deleteDamage(damageId);
            }

            //Hvis en beskrivelse og pris er udfyldt, oprettes en ny skade og hvis denne
            // skade allerede har et id, betyder det, at en skade er blevet redigeret eller beholdt.
            else if (description != null && !description.isBlank() && price != null) {

                Damage damage = new Damage();

                damage.setDamageReportId(damageReportId);
                damage.setDescription(description);
                damage.setPrice(price);

                if (damageId > 0) {

                    damage.setDamageId(damageId);
                    damageRepository.editDamage(damage);

                //Hvis beskrivelse og pris er udfyldt, men derimod har
                // id på 0, så betyder det, at en ny skade er tilføjet.
                } else {
                    damageRepository.createDamage(damage);
                }
            }
        }
    }
}
