package com.Payilagam.ParkingManagementSystem.Repo;

import com.Payilagam.ParkingManagementSystem.Entity.Tariff;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface  TraiffRepo extends JpaRepository<Tariff, Long> {
    public Optional<Tariff> findByDuration(int duration);

}
