package com.garage.exception;

public class VehicleAlreadyExistsException extends RuntimeException {
    public VehicleAlreadyExistsException(String licensePlate) {
        super("Vehicle with license plate " + licensePlate + " already exists.");
    }
}

