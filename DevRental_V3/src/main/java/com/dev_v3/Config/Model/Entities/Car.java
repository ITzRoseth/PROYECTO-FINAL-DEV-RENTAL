package com.dev_v3.Config.Model.Entities;

public class Car extends Vehicle {
    public Car(String plate, String brand) {
        super(plate, brand);
    }
    @Override
    public String getType() {
        return "Automóvil";
    }
}
