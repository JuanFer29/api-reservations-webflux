package com.edteam.reservations;

import com.edteam.reservations.controller.ReservationStreamController;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackageClasses = ReservationStreamController.class)
public class ApiReservationsApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApiReservationsApplication.class, args);
    }

}