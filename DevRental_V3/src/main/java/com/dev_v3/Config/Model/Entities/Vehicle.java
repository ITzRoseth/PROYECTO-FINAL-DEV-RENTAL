package com.dev_v3.Config.Model.Entities;

public abstract class Vehicle {
    private String plate;
    private String brand;

    public Vehicle(String plate, String brand) {
        this.plate = plate;
        this.brand = brand;
    }

    public String getPlate() {
        return plate;
    }

    public String getBrand() {
        return brand;
    }

    public abstract String getType();
}
