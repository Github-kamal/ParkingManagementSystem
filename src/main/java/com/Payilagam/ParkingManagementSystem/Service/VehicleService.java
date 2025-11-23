package com.Payilagam.ParkingManagementSystem.Service;

import com.Payilagam.ParkingManagementSystem.Controller.ParkingException;
import com.Payilagam.ParkingManagementSystem.DTO.VehicleIntimeDTO;
import com.Payilagam.ParkingManagementSystem.Entity.Tariff;
import com.Payilagam.ParkingManagementSystem.Entity.Vehicle;
import com.Payilagam.ParkingManagementSystem.Pojo.TariffPojo;
import com.Payilagam.ParkingManagementSystem.Pojo.VehiclePojo;
import com.Payilagam.ParkingManagementSystem.Repo.TraiffRepo;
import com.Payilagam.ParkingManagementSystem.Repo.VehicleRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class VehicleService {

    @Autowired
    VehicleRepo vehicleRepo;
    @Autowired
    TraiffRepo traiffRepo;

    public int durationInHours;
    public LocalDateTime currentTime;
    //static Logger logger = LoggerFactory.getLogger(VehicleService.class);
    public String addVehicle(VehiclePojo pojo) {
        Vehicle vehicle = new Vehicle(null, pojo.getVehicleNumber(), pojo.getVehicleType(), pojo.getBrand(), pojo.getColour());
        vehicleRepo.save(vehicle);
        return "Vehicle added successfully";

    }

    public String getVehicle(Long id) {
        Optional<?> opt = vehicleRepo.findById(id);
        if (opt.isPresent()) {
            Vehicle vehicle = (Vehicle) opt.get();
            VehicleIntimeDTO dto = new VehicleIntimeDTO(vehicle.getId(), vehicle.getVehicleNumber(), vehicle.getInTime());
            //get the inTime from vehicle entity and calculate the amount based on tariff
            durationInHours = (int) Duration.between(vehicle.getInTime(), LocalDateTime.now()).toHours();

            Optional<Tariff> tariffOpt = traiffRepo.findByDuration(durationInHours);
            int amount = 0;
            if (tariffOpt.isPresent()) {
                Tariff tariff = tariffOpt.get();
                amount = tariff.getAmount();
                int tariffamount = amount * durationInHours;
                return "VehiclePojo{" +
                        "id=" + dto.getVehicleId() +
                        ", vehicleNumber='" + dto.getVehicleNumber() + '\'' +
                        ", inTime=" + dto.getInTime() +
                        ", durationInHours=" + durationInHours +
                        ", amount=" + tariffamount +
                        '}';

                }
                    else {
                throw new ParkingException("Tariff for duration " + durationInHours + " not found");
            }

        }
        else {
            throw new ParkingException("Vehicle with " + id + " not found");
        }
    }

    public String updateTariff(TariffPojo pojo) {
        // Logic to calculate tariff based on duration
        Tariff tariff = new Tariff(null, pojo.getDuration(), pojo.getAmount());
        traiffRepo.save(tariff);
        return "New tariff is updated";
    }

    public String amendTariff(TariffPojo pojo) {
        Optional<Tariff> opt = traiffRepo.findById(pojo.getId());
        if (opt.isPresent()) {
            Tariff tariff = opt.get();
            tariff.setDuration(pojo.getDuration());
            tariff.setAmount(pojo.getAmount());
            traiffRepo.save(tariff);
            return "Tariff updated successfully";
        } else {
            throw new ParkingException("Tariff with "+pojo.getId()+" not found");
        }
    }

    public String deleteTariff(Long id) {
        Optional<Tariff> opt = traiffRepo.findById(id);
        if (opt.isPresent()) {
            traiffRepo.deleteById(id);
            return "Tariff deleted successfully";
        } else {
            throw new ParkingException("Tariff with "+id+" not found");
        }
    }
}
