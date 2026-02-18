package org.hartford.jpademo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class VehicleRepair {
    @Id
    @GeneratedValue
    private Long id;
    @Column(nullable = false)
    private String vehicleNumber;
    @Column(nullable = false)
    private String repairType;
    @Column(nullable = false)
    private String mechanicName;
    private Double cost;

    public VehicleRepair() {
    }

    public VehicleRepair(Long id, String vehicleNumber, String repairType, String mechanicName, Double cost) {
        this.id = id;
        this.vehicleNumber = vehicleNumber;
        this.repairType = repairType;
        this.mechanicName = mechanicName;
        this.cost = cost;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public String getRepairType() {
        return repairType;
    }

    public void setRepairType(String repairType) {
        this.repairType = repairType;
    }

    public String getMechanicName() {
        return mechanicName;
    }

    public void setMechanicName(String mechanicName) {
        this.mechanicName = mechanicName;
    }

    public Double getCost() {
        return cost;
    }

    public void setCost(Double cost) {
        this.cost = cost;
    }

    @Override
    public String toString() {
        return "VehicleRepair{" +
                "id=" + id +
                ", vehicleNumber='" + vehicleNumber + '\'' +
                ", repairType='" + repairType + '\'' +
                ", mechanicName='" + mechanicName + '\'' +
                ", cost=" + cost +
                '}';
    }
}
