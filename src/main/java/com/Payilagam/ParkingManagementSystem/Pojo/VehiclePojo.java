package com.Payilagam.ParkingManagementSystem.Pojo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;

public class VehiclePojo {

    private Long id;

    public VehiclePojo(Long id, String vehicleNumber, String vehicleType, String brand, String colour) {
        this.id = id;
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.brand = brand;
        this.colour = colour;
    }

    public VehiclePojo() {
        // no-arg for Jackson
    }

    private String vehicleNumber;  // 4-digit vehicle number

    private String vehicleType;    // car, bike, truck

    private String brand;          // Mandatory brand

    private String colour;         // Mandatory colour

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime inTime;  // server-generated; read-only for incoming JSON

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

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public LocalDateTime getInTime() {
        return inTime;
    }

    // no setter for inTime: server generates it

}