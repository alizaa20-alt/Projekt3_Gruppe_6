package com.example.eksamensprojekt_bilabonnement.model;

import java.time.LocalDate;

public class DamageReport {
    private int id;
    private int rentalAgreementId;
    private LocalDate reportDate;
    private int employeeId;
    private double totalPrice;

    public DamageReport(int id, int rentalAgreementId, LocalDate reportDate, int employeeId, double totalPrice) {
        this.id = id;
        this. rentalAgreementId = rentalAgreementId;
        this.reportDate = reportDate;
        this.employeeId = employeeId;
        this.totalPrice = totalPrice;
    }

    public DamageReport() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getRentalAgreementId() {
        return rentalAgreementId;
    }

    public void setRentalAgreementId(int rentalAgreementId) {
        this.rentalAgreementId = rentalAgreementId;
    }

    public LocalDate getReportDate() {
        return reportDate;
    }

    public void setReportDate(LocalDate reportDate) {
        this.reportDate = reportDate;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }
}
