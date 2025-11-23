package com.Payilagam.ParkingManagementSystem.Controller;

import com.Payilagam.ParkingManagementSystem.Pojo.ErrorPojo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionController
{
    @ExceptionHandler(ParkingException.class)
    public ResponseEntity  handleParkingException(ParkingException ex){
        System.err.println("An parking exception occurred: " + ex.getMessage());

        ErrorPojo error = new ErrorPojo(ex.getMessage(), System.currentTimeMillis(), 400);
        return ResponseEntity.status(400).body(error);
    }

}

