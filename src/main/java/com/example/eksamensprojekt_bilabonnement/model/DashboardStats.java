package com.example.eksamensprojekt_bilabonnement.model;

import java.math.BigDecimal;

public class DashboardStats {

    private final int activeRentals;
    private final BigDecimal monthlyTotal;

    public DashboardStats(int activeRentals, BigDecimal monthlyTotal) {
        this.activeRentals = activeRentals;
        this.monthlyTotal = monthlyTotal;
    }

    public int getActiveRentals() {
        return activeRentals;
    }

    public BigDecimal getMonthlyTotal() {
        return monthlyTotal;
    }
}
