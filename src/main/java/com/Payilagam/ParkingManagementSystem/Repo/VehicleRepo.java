package com.Payilagam.ParkingManagementSystem.Repo;

import com.Payilagam.ParkingManagementSystem.Entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepo extends JpaRepository<Vehicle,Long> {
}
