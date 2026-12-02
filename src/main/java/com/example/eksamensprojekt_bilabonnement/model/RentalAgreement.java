package com.example.eksamensprojekt_bilabonnement.model;

import java.time.LocalDate;

public class RentalAgreement {
    private int id;
    private int employeeId;
    private int carId;
    private int customerId;
    private int pickupLocationId;
    private int returnLocationId;
    private SubscriptionType subscriptionType;
    private double price;
    private LocalDate startDate;
    private LocalDate endDate;

    public RentalAgreement(int id, int employeeId, int carId, int customerId,
                           int pickupLocationId, int returnLocationId, SubscriptionType subscriptionType,
                           double price, LocalDate startDate, LocalDate endDate) {
        this.id = id;
        this.employeeId = employeeId;
        this.carId = carId;
        this.customerId = customerId;
        this.pickupLocationId = pickupLocationId;
        this.returnLocationId = returnLocationId;
        this.subscriptionType = subscriptionType;
        this.price = price;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public RentalAgreement() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public int getCarId() {
        return carId;
    }

    public void setCarId(int carId) {
        this.carId = carId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getPickupLocationId() {
        return pickupLocationId;
    }

    public void setPickupLocationId(int pickupLocationId) {
        this.pickupLocationId = pickupLocationId;
    }

    public int getReturnLocationId() {
        return returnLocationId;
    }

    public void setReturnLocationId(int returnLocationId) {
        this.returnLocationId = returnLocationId;
    }

    public SubscriptionType getSubscriptionType() {
        return subscriptionType;
    }

    public void setSubscriptionType(SubscriptionType subscriptionType) {
        this.subscriptionType = subscriptionType;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}
