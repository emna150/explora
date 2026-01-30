package com.explora.hebergement.model;

import java.time.LocalDateTime;

public class Hebergement {

    private int idHebergement;
    private String nom;
    private String type;
    private String localisation;
    private String description;
    private double prixParNuit;

    private Double latitude;
    private Double longitude;

    private double noteMoyenne;
    private LocalDateTime dateCreation;
}
