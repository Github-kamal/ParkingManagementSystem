package com.Payilagam.ParkingManagementSystem.Controller;


import com.Payilagam.ParkingManagementSystem.Pojo.TariffPojo;
import com.Payilagam.ParkingManagementSystem.Service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.Payilagam.ParkingManagementSystem.Pojo.VehiclePojo;

//Logger logger = LoggerFactory.getLogger(ParkingController.class);
@RestController
@RequestMapping("/parking")


public class ParkingController {

    @Autowired
    VehicleService vs;

    @PostMapping("/vehicle")
        //logger.info("Adding a new vehicle");
            public void addVehicle(@RequestBody VehiclePojo pojo){
        vs.addVehicle(pojo);
    }


    @GetMapping("/vehicle/{id}")
        //logger.info("Fetching vehicle details for ID: " + id);
            public ResponseEntity<?> getVehicle(@PathVariable Long id)
    {

        return ResponseEntity.ok(vs.getVehicle(id));
    }

    @PostMapping("/tariff")
    public ResponseEntity<?> calculateTariff(@RequestBody TariffPojo pojo) {
        // Logic to calculate tariff based on duration
        return  ResponseEntity.ok (vs.updateTariff(pojo));

    }
    @PutMapping("/tariff")
    public ResponseEntity<?> putTariff(@RequestBody TariffPojo pojo) {
        return ResponseEntity.ok(vs.amendTariff(pojo));
    }

    @DeleteMapping("/tariff/{id}")
    public ResponseEntity<?> deleteTariff(@PathVariable Long id) {
        return ResponseEntity.ok(vs.deleteTariff(id));
    }

    /*@GetMapping("/vehicle/{id}")
    public

     */
}
