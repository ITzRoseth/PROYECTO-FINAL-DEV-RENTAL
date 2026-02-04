package com.dev_v3.Config.Model.Factory;

import com.dev_v3.Config.Model.Entities.Car;
import com.dev_v3.Config.Model.Entities.Motorcycle;
import com.dev_v3.Config.Model.Entities.Vehicle;

public class VehicleFactory {
    public static Vehicle createVehicle(String type, String plate, String brand) {
        if (type.equalsIgnoreCase("Car")) return new Car(plate, brand);
        if (type.equalsIgnoreCase("Motorcycle")) return new Motorcycle(plate, brand);
        throw new IllegalArgumentException("Tipo de vehículo no soportado.");
    }
}