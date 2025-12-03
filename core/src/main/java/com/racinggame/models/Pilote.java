package com.racinggame.models;

import lombok.*;

@NoArgsConstructor @AllArgsConstructor @Getter @Setter @ToString
public class Pilote {
    private Long id;
    private String nom;
    private String prenom;
    private String telephone;
    private String email;
    private String motDePasse;
    private Course course;

    private Vehicule vehicule;

    public void controlAccelerer() {
        vehicule.accelerer();
    }

    public void controlFreiner() {
        vehicule.freiner();
    }

    public void controlTourner(double angle) {
        vehicule.tourner(angle);
    }
}
