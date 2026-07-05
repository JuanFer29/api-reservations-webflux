package com.edteam.reservations.controller;

import com.edteam.reservations.model.ReservationEvent;
import com.edteam.reservations.util.ReservationFilters;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.List;

@RestController
public class ReservationStreamController {

    @GetMapping("/api/reservations/stream")
    public Flux<ReservationEvent> streamReservations() {

        ReservationEvent reserva1 = new ReservationEvent(
                "R001",
                "Juan Perez",
                250.0,
                List.of("juan.perez@email.com")
        );

        ReservationEvent reserva2 = new ReservationEvent(
                "R002",
                "Maria Lopez",
                320.0,
                List.of("maria.lopez@email.com")
        );

        ReservationEvent reserva3 = new ReservationEvent(
                "R003",
                "Carlos Ruiz",
                180.0,
                List.of("carlos.ruiz@email.com")
        );

        ReservationEvent reservaInvalida1 = new ReservationEvent(
                "R004",
                "Ana Torres",
                -50.0,
                List.of("ana.torres@email.com")
        );

        ReservationEvent reservaInvalida2 = new ReservationEvent(
                "R005",
                "Luis Gomez",
                400.0,
                List.of()
        );

        ReservationEvent reservaPorDefecto = new ReservationEvent(
                "DEFAULT",
                "Reserva generica",
                1.0,
                List.of("default@email.com")
        );

        return Flux.just(
                        reserva1,
                        reserva2,
                        reserva3,
                        reservaInvalida1,
                        reservaInvalida2
                )
                .filter(ReservationFilters.VALID_RESERVATION)
                .doOnNext(ReservationFilters.PRINT_EVENT)
                .defaultIfEmpty(reservaPorDefecto);
    }
}