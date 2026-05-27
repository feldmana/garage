package com.garage.service;

import tools.jackson.databind.ObjectMapper;
import com.garage.exception.VehicleAlreadyExistsException;
import com.garage.exception.VehicleNotFoundException;
import com.garage.model.GarageData;
import com.garage.model.Vehicle;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
public class GarageService {
    private Map<String, Vehicle> garageVehicles = new ConcurrentHashMap<>();
    private Map<Vehicle.VehicleStatus,List<Vehicle>> garageVehicleStatuses = new HashMap<>();
    private double totalProfit = 0;

    @Value("${garage.data.file}")
    private String dataFile;

    private final ObjectMapper objectMapper;

    public GarageService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @PostConstruct
    private void loadFromFile() {
        File file = new File(dataFile);
        if (file.exists()) {
            try {
                GarageData data = objectMapper.readValue(file, GarageData.class);
                this.garageVehicles.putAll(data.getVehicles());
                this.totalProfit = data.getTotalProfit();
                //TODO consider logs
                System.out.println("Garage data loaded successfully. Vehicles: " + garageVehicles.size());
            } catch (Exception e) {
                //TODO maybe need to add some handle , maybe new file
                System.err.println("Failed to load garage data, starting fresh. Reason: " + e.getMessage());
            }
        }
    }

    public void insert(Vehicle vehicle){
        if (garageVehicles.containsKey(vehicle.getLicensePlate())) {
            throw new VehicleAlreadyExistsException(vehicle.getLicensePlate());
        }
        vehicle.setStatus(Vehicle.VehicleStatus.NEW);
        garageVehicles.put(vehicle.getLicensePlate(), vehicle);
        synchronized(vehicle){
            saveToFile();
        }

    }

    public void changeStatus(String licensePlate, Vehicle.VehicleStatus newStatus){
        Vehicle vehicle = getVehicleByLicencePlate(licensePlate);
        vehicle.setStatus(newStatus);
        if (newStatus == Vehicle.VehicleStatus.RELEASED) {
            totalProfit += vehicle.getFixPrice();
            garageVehicles.remove(licensePlate);
        } else {
            garageVehicles.put(licensePlate, vehicle);
        }
        saveToFile();
    }

    public List<Vehicle> getVehiclesByStatus(Vehicle.VehicleStatus status) {
        if (status == Vehicle.VehicleStatus.RELEASED) {
            throw new IllegalArgumentException("Cannot query released vehicles — they are removed from the garage.");
        }

        return garageVehicles.values().stream()
                .filter(v -> v.getStatus() == status)
                .toList();
    }

    public Vehicle getVehicleByLicencePlate(String licensePlate) {
        Vehicle vehicle = garageVehicles.get(licensePlate);
        if (vehicle == null) {
            throw new VehicleNotFoundException(licensePlate);
        }
        return vehicle;
    }

    public List<Vehicle> getVehiclesByKeyword(String keyword) {
        return garageVehicles.values().stream()
                .filter(v -> v.getDescription() != null &&
                        v.getDescription().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Vehicle> getVehiclesByManufacturingYearSorted() {
        return garageVehicles.values().stream()
                .sorted(Comparator.comparingInt(Vehicle::getYear))
                .collect(Collectors.toList());
    }


    public double getTotalProfit() {
        return totalProfit;
    }

    private void saveToFile() {
        try {
            File file = new File(dataFile);
            file.getParentFile().mkdirs();
            objectMapper.writeValue(file, new GarageData(garageVehicles, totalProfit));
        } catch (Exception e) {
            System.err.println("Failed to save garage data. Reason: " + e.getMessage());
        }
    }

}
