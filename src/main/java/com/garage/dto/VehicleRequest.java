package com.garage.dto;

import com.garage.model.Car;
import com.garage.model.Motorcycle;
import com.garage.model.Truck;
import com.garage.model.Vehicle;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VehicleRequest {
    private Vehicle.VehicleType type;
    private String licensePlate;
    private String description;
    private int year;

    private Double weightLimit;

    private Boolean extraSeat;

    public Vehicle toVehicle() {
        return switch (type) {
            case CAR -> new Car(licensePlate, description, year);
            case TRUCK -> new Truck(licensePlate, description, year, weightLimit != null ? weightLimit : 0);
            case MOTORCYCLE -> new Motorcycle(licensePlate, description, year, extraSeat != null && extraSeat);
            default -> throw new IllegalArgumentException("Unknown vehicle type: " + type);
        };
    }
}

