package com.garage.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Car extends Vehicle {

    public Car(String licensePlate, String description, int year) {
        super(VehicleType.CAR, licensePlate, description, year);
    }

    @Override
    public double getFixPrice() {
        return 2000;
    }
}