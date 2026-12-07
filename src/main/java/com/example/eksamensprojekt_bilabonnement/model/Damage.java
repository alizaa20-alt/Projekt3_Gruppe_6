package com.example.eksamensprojekt_bilabonnement.model;

public class Damage {
    private int damage_id;
    private String description;
    private double price;
    private int damageReportId;

    public Damage(int damage_id, String description, double price, int damageReportId) {
        this.damage_id = damage_id;
        this.description = description;
        this.price = price;
        this.damageReportId = damageReportId;
    }

    public Damage() {}

    public int getDamage_id() {
        return damage_id;
    }

    public void setDamage_id(int damage_id) {
        this.damage_id = damage_id;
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
