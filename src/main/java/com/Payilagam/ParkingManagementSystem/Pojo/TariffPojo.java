package com.Payilagam.ParkingManagementSystem.Pojo;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class TariffPojo {

    private Long id;
    private int duration;   // Duration in hours
    private int amount;     // Tariff amount

    public TariffPojo() {
    }

    public TariffPojo(Long id, int amount, int duration) {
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
