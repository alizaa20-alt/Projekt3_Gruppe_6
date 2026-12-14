package com.example.eksamensprojekt_bilabonnement.model;

public class Damage {
    private int damageId;
    private String description;
    private double price;
    private int damageReportId;

    public Damage(int damageId, String description, double price, int damageReportId) {
        this.damageId = damageId;
        this.description = description;
        this.price = price;
        this.damageReportId = damageReportId;
    }

    public Damage() {}

    public int getDamageId() {
        return damageId;
    }

    public void setDamageId(int damageId) {
        this.damageId = damageId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getDamageReportId() {
        return damageReportId;
    }

    public void setDamageReportId(int damageReportId) {
        this.damageReportId = damageReportId;
    }
}
