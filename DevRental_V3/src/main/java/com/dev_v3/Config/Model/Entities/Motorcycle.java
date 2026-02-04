package com.dev_v3.Config.Model.Entities;

public class Motorcycle extends Vehicle {
    public Motorcycle(String plate, String brand) {
        super(plate, brand);
    }

    @Override public String getType() {
        return "Motocicleta";
    }
}