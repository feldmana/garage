package com.garage.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Motorcycle extends Vehicle {
    private boolean extraSeat;

    public Motorcycle(String licensePlate, String description, int year, boolean extraSeat) {
        super(VehicleType.MOTORCYCLE, licensePlate, description, year);
        this.extraSeat = extraSeat;
    }

    @Override
    public double getFixPrice() {
        return 1000;
    }
}