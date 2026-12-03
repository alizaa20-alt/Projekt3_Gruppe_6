package com.example.eksamensprojekt_bilabonnement.model;

public class Car {
    private int id;
    private String licensePlate;
    private String vehicleNumber;
    private String brand;
    private String model;
    private Status status;
    private FuelType fuelType;
    private Transmission transmission;

    public Car(int id, String licensePlate, String vehicleNumber, String brand,
               String model, Status status, FuelType fuelType, Transmission transmission) {
        this.id = id;
        this.licensePlate = licensePlate;
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        this.model = model;
        this.status = status;
        this.fuelType = fuelType;
        this.transmission = transmission;
    }

    public Car() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicle_number(String vehicle_number) {
        this.vehicleNumber = vehicle_number;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public FuelType getFuelType() {
        return fuelType;
    }

    public void setFuelType(FuelType fuelType) {
        this.fuelType = fuelType;
    }

    public Transmission getTransmission() {
        return transmission;
    }

    public void setTransmission(Transmission transmission) {
        this.transmission = transmission;
    }
}
