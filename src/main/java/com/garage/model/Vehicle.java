package com.garage.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = Car.class, name = "CAR"),
        @JsonSubTypes.Type(value = Truck.class, name = "TRUCK"),
        @JsonSubTypes.Type(value = Motorcycle.class, name = "MOTORCYCLE")
})
public abstract class Vehicle {
    private VehicleType type;
    private String licensePlate;
    private String description;
    private int year;
    private VehicleStatus status;

    public enum VehicleType {
        CAR, MOTORCYCLE, TRUCK
    }

    public enum VehicleStatus {
        NEW, IN_PROCESS, FIXED, RELEASED
    }

    public Vehicle(VehicleType type, String licensePlate, String description, int year) {
        this.type = type;
        this.licensePlate = licensePlate;
        this.description = description;
        this.year = year;
        this.status = VehicleStatus.NEW;
    }

    protected Vehicle() {}

    public abstract double getFixPrice();
}