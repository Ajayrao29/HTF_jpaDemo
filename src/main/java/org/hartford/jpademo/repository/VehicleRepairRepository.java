package org.hartford.jpademo.repository;

import org.hartford.jpademo.entity.VehicleRepair;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepairRepository extends JpaRepository<VehicleRepair, Long> {
}
