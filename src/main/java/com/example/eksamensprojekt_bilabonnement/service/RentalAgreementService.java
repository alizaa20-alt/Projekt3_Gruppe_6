package com.example.eksamensprojekt_bilabonnement.service;

import com.example.eksamensprojekt_bilabonnement.model.RentalAgreement;
import com.example.eksamensprojekt_bilabonnement.model.Status;
import com.example.eksamensprojekt_bilabonnement.repository.CarRepository;
import com.example.eksamensprojekt_bilabonnement.repository.RentalAgreementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Service
public class RentalAgreementService {

    @Autowired
    RentalAgreementRepository rentalAgreementRepository;

    @Autowired
    CarRepository carRepository;

    // Denne metode skal returnere alle aktive lejeaftaler, så antallet af aktive
    // lejeaftaler vises på dashboarded i forretningsudvikling.

    public ArrayList<RentalAgreement> getActiveRentalAgreements() {
        ArrayList<RentalAgreement> allAgreements = rentalAgreementRepository.getAllRentalAgreements();
        ArrayList<RentalAgreement> activeAgreements = new ArrayList<>();

        for (RentalAgreement agreement : allAgreements) {

            if(!agreement.getStartDate().isAfter(LocalDate.now()) &&
               !agreement.getEndDate().isBefore(LocalDate.now())) {

                activeAgreements.add(agreement);
            }
        }

        return activeAgreements;
    }

    //Hvis den redigerede lejeaftale får en anden bil end tidligere,
    //sættes den gamle bil  til ledig og den nye bil sættes lejet.
    public void updateCarInAgreement(RentalAgreement agreement, RentalAgreement oldAgreement) {
        if(oldAgreement.getCarId() != agreement.getCarId()){
            carRepository.updateCarStatus(oldAgreement.getCarId(), Status.Ledig);
            carRepository.updateCarStatus(agreement.getCarId(), Status.Lejet);
        }
    }
}
