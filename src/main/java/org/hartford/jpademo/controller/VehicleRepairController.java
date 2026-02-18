package org.hartford.jpademo.controller;

import org.hartford.jpademo.entity.VehicleRepair;
import org.hartford.jpademo.service.VehicleRepairService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vehiclerepairs")
public class VehicleRepairController {
    @Autowired
    VehicleRepairService vehicleRepairService;

    @GetMapping
    public List<VehicleRepair> getAllVehicleRepairs() {
        return vehicleRepairService.getAll();
    }

    @GetMapping("/{id}")
    public VehicleRepair getById(@PathVariable Long id) {
        return vehicleRepairService.findById(id);
    }

    @PostMapping
    public ResponseEntity<VehicleRepair> addVehicleRepair(@RequestBody VehicleRepair vehicleRepair) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehicleRepairService.addVehicleRepair(vehicleRepair));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VehicleRepair> updateVehicleRepair(@PathVariable Long id, @RequestBody VehicleRepair vehicleRepair) {
        return ResponseEntity.status(HttpStatus.OK).body(vehicleRepairService.updateVehicleRepair(id, vehicleRepair));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteVehicleRepair(@PathVariable Long id) {
        if (vehicleRepairService.deleteById(id)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
