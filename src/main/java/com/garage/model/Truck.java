package com.garage.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Truck extends Vehicle {
    private double weightLimit;

    public Truck(String licensePlate, String description, int year, double weightLimit) {
        super(VehicleType.TRUCK, licensePlate, description, year);
        this.weightLimit = weightLimit;
    }


    @Override
    public double getFixPrice() {
        return 5000;
    }
}