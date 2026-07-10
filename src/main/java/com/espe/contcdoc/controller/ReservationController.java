package com.espe.contcdoc.controller;

import com.espe.contcdoc.model.ReservationEvent;
import com.espe.contcdoc.util.ReservationFilters;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.List;

@RestController
public class ReservationController {

    @GetMapping(value = "/api/reservations/stream", produces = "application/json")
    public Flux<ReservationEvent> streamReservations() {

        ReservationEvent defaultEvent = new ReservationEvent(
                "DEFAULT-0",
                "Sin Pasajero",
                0.0,
                List.of()
        );

        return Flux.just(
                        new ReservationEvent("R1", "Ana Torres", 150.0, List.of("ana@mail.com")),
                        new ReservationEvent("R2", "Luis Perez", 220.5, List.of("luis@mail.com", "l2@mail.com")),
                        new ReservationEvent("R3", "Maria Ruiz", 99.9, List.of("maria@mail.com")),
                        new ReservationEvent("R4", "Carlos Diaz", -10.0, List.of("carlos@mail.com")),
                        new ReservationEvent("R5", "Sofia Leon", 75.0, List.of())
                )
                .filter(ReservationFilters.isValidReservation)
                .doOnNext(ReservationFilters.printReservation)
                .defaultIfEmpty(defaultEvent);
    }
}