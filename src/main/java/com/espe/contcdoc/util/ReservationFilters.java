package com.espe.contcdoc.util;

import com.espe.contcdoc.model.ReservationEvent;

import java.util.function.Consumer;
import java.util.function.Predicate;

public class ReservationFilters {

    // Predicate
    public static final Predicate<ReservationEvent> isValidReservation = event ->
            event.getPrice() != null
                    && event.getPrice() > 0
                    && event.getEmails() != null
                    && !event.getEmails().isEmpty();

    // Consumer
    public static final Consumer<ReservationEvent> printReservation = event ->
            System.out.println("Procesando reserva -> " + event);
}