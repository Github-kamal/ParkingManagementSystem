package com.Payilagam.ParkingManagementSystem.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

@Entity
@Table(name = "Vehicle_details")
public class Vehicle {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotNull
    @Size(min = 4, max = 4)
    @Column(name = "vehicle_Number")
    private String vehicleNumber;  // 4-digit vehicle number

    @NotNull
    @Column(name = "vehicle_Type")
    private String vehicleType;    // car, bike, truck

    @NotNull
    @Column(name = "brand")
    private String brand;          // Mandatory brand

    @NotNull
    @Column(name = "colour")
    private String colour;         // Mandatory colour



    @NotNull
    @Column(name = "in_Time", updatable = false)
    private LocalDateTime inTime;


    // Constructor to auto-set inTime
    public Vehicle() {
    }


    public Vehicle(Long id, String vehicleNumber, String vehicleType, String brand, String colour) {
        this.id = id;
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.brand = brand;
        this.colour = colour;

    }

    @PrePersist
    protected void onCreate() {
        if (this.inTime == null) {
            this.inTime = LocalDateTime.now();
        }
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

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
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

    public LocalDateTime getInTime() {
        return inTime;
    }


}
