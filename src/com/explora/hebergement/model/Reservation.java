package com.explora.hebergement.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Reservation {

    private int idReservation;
    private int idHebergement;

    private String nomClient;
    private String emailClient;

    private LocalDate dateCheckin;
    private LocalDate dateCheckout;

    private String statut;
    private double prixTotal;

    private LocalDateTime dateReservation;
}

