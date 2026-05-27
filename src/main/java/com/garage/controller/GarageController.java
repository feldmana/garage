package com.garage.controller;

import com.garage.model.Vehicle;
import com.garage.dto.VehicleRequest;
import com.garage.service.GarageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class GarageController {
    private final GarageService garageService;

    public GarageController(GarageService garageService) {
        this.garageService = garageService;
    }

    @PostMapping
    public ResponseEntity<String> insert(@RequestBody VehicleRequest request) {
        garageService.insert(request.toVehicle());
        return ResponseEntity.ok("Vehicle inserted successfully");
    }

    @PutMapping("/{licensePlate}/status")
    public ResponseEntity<String> updateStatus(@PathVariable String licensePlate,
                                               @RequestParam Vehicle.VehicleStatus status) {
        garageService.changeStatus(licensePlate, status);
        return ResponseEntity.ok("Status updated successfully");
    }

    @GetMapping("/{licensePlate}")
    public ResponseEntity<Vehicle> getByPlate(@PathVariable String licensePlate) {
        return ResponseEntity.ok(garageService.getVehicleByLicencePlate(licensePlate));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Vehicle>> getByStatus(@PathVariable Vehicle.VehicleStatus status) {
        if (status == Vehicle.VehicleStatus.RELEASED) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(garageService.getVehiclesByStatus(status));
    }

    @GetMapping("/search")
    public ResponseEntity<List<Vehicle>> getByKeyword(@RequestParam String keyword) {
        return ResponseEntity.ok(garageService.getVehiclesByKeyword(keyword));
    }

    @GetMapping("/sorted/year")
    public ResponseEntity<List<Vehicle>> getSortedByYear() {
        return ResponseEntity.ok(garageService.getVehiclesByManufacturingYearSorted());
    }

    @GetMapping("/profit")
    public ResponseEntity<Double> getTotalProfit() {
        return ResponseEntity.ok(garageService.getTotalProfit());
    }
}
