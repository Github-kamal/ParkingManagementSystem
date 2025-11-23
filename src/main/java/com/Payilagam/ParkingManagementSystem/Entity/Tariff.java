package com.Payilagam.ParkingManagementSystem.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "tariff")
public class Tariff {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int duration;   // Duration in hours
    private int amount;     // Tariff amount

    public Tariff() {
    }

    public Tariff(Long id, int amount, int duration) {
        this.id = id;
        this.amount = amount;
        this.duration = duration;
    }

    @Override
    public String toString() {
        return "Tariff{" +
                "id=" + id +
                ", duration=" + duration +
                ", amount=" + amount +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }
}
