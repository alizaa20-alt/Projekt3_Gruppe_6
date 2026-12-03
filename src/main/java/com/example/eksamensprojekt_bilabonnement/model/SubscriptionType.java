package com.example.eksamensprojekt_bilabonnement.model;

public enum SubscriptionType {
    MINI("Mini - 3 måneder", 3, 3.699),
    BASIC("Basic - 6 måneder", 6, 3.499),
    MEDIUM("Medium - 12 måneder", 12, 3.299),
    PLUS("Plus - 24 måneder", 23,3.099),
    PREMIUM("Premium - 36 måneder", 36, 2.899);


    private final String displayName;
    private final int durationMonths;
    private final double monthlyPrice;

    SubscriptionType(String displayName, int durationMonths, double monthlyPrice) {
        this.displayName = displayName;
        this.durationMonths = durationMonths;
        this.monthlyPrice = monthlyPrice;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getDurationMonths() {
        return durationMonths;
    }

    public double getMonthlyPrice() {
        return monthlyPrice;
    }
}
