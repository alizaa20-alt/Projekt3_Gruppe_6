package com.example.eksamensprojekt_bilabonnement.service;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DamageReportServiceTest {

    //Test af happy flow
    @Test
    void calculateTotalPriceWithEmptyRows() {

        //Arrange
        DamageReportService service = new DamageReportService();
        ArrayList<String> damages = new ArrayList<>();
        damages.add("bule");
        damages.add("");
        damages.add("ridse");

        ArrayList<Double> prices = new ArrayList<>();
        prices.add(500.0);
        prices.add(null);
        prices.add(300.0);

        //Act
        double total = service.calculateTotalPrice(damages, prices);

        //Assert
        assertEquals(800.0, total);
    }

    //Test af exception flow
    @Test
    void calculateTotalPriceWithDifferentListSizes() {

        //Arrange
        DamageReportService service = new DamageReportService();
        ArrayList<String> damages = new ArrayList<>();
        damages.add("bule");
        damages.add("ridse");
        damages.add("fladt dæk");


        ArrayList<Double> prices = new ArrayList<>();
        prices.add(500.0);
        prices.add(300.0);

        //Act + assert
        assertThrows(IllegalArgumentException.class, () ->
                service.calculateTotalPrice(damages, prices));

    }

}
