package com.Payilagam.ParkingManagementSystem.DTO;

import java.time.LocalDateTime;

public class VehicleIntimeDTO {



    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public long getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(long vehicleId) {
        this.vehicleId = vehicleId;
    }

    public LocalDateTime getInTime() {
        return inTime;
    }

    public void setInTime(LocalDateTime inTime) {
        this.inTime = inTime;
    }



    public VehicleIntimeDTO(long vehicleId, String vehicleNumber, LocalDateTime inTime) {
        this.vehicleId = vehicleId;
        this.vehicleNumber = vehicleNumber;
        this.inTime = inTime;
    }

    public VehicleIntimeDTO() {
    }

    long vehicleId;
    String vehicleNumber;
    LocalDateTime inTime;


}
