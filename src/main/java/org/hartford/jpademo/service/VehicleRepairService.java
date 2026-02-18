package org.hartford.jpademo.service;

import org.hartford.jpademo.entity.VehicleRepair;
import org.hartford.jpademo.repository.VehicleRepairRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleRepairService {
    @Autowired
    VehicleRepairRepository vehicleRepairRepository;

    public VehicleRepair addVehicleRepair(VehicleRepair vehicleRepair) {
        return vehicleRepairRepository.save(vehicleRepair);
    }

    public boolean deleteById(Long id) {
        if (vehicleRepairRepository.existsById(id)) {
            vehicleRepairRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<VehicleRepair> getAll() {
        return vehicleRepairRepository.findAll();
    }

    public VehicleRepair updateVehicleRepair(Long id, VehicleRepair vehicleRepair) {
        VehicleRepair v = findById(id);
        if (v == null) return null;
        v.setVehicleNumber(vehicleRepair.getVehicleNumber());
        v.setRepairType(vehicleRepair.getRepairType());
        v.setMechanicName(vehicleRepair.getMechanicName());
        v.setCost(vehicleRepair.getCost());
        vehicleRepairRepository.save(v);
        return v;
    }

    public VehicleRepair findById(Long id) {
        return vehicleRepairRepository.findById(id).orElse(null);
    }
}
