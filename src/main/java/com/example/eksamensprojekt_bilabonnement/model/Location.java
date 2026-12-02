package com.example.eksamensprojekt_bilabonnement.model;

import java.time.LocalDate;

public class Location {
    private int id;
    private String city;
    private String street_name;
    private int street_number;

    public Location(int id, String city, String street_name, int street_number) {
        this.id = id;
        this.city = city;
        this.street_name = street_name;
        this.street_number = street_number;
    }

    public Location() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getStreet_name() {
        return street_name;
    }

    public void setStreet_name(String street_name) {
        this.street_name = street_name;
    }

    public int getStreet_number() {
        return street_number;
    }

    public void setStreet_number(int street_number) {
        this.street_number = street_number;
    }
}
