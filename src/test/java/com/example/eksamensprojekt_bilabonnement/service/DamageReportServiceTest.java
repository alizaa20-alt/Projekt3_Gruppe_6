package com.example.eksamensprojekt_bilabonnement.service;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DamageReportServiceTest {

    DamageReportService service = new DamageReportService();

    @Test
    void calculatesCorrectTotal() {
        double total = service.calculateTotalPrice(
                new ArrayList<>(List.of("Bule", "Ridse")),
                new ArrayList<>(List.of(500.0, 250.0))
        );

        assertEquals(750.0, total);
    }

    @Test
    void rejectsNegativePrice() {
        assertThrows(IllegalArgumentException.class, () ->
                service.calculateTotalPrice(
                        new ArrayList<>(List.of("Bule")),
                        new ArrayList<>(List.of(-100.0))
                )
        );
    }
}
