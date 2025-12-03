package com.racinggame.models;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class Voiture extends Vehicule {

    private double boost;   // valeur du turbo (0–1 par ex.)
    private String textureKey;

    public void activerTurbo() {
        vitesse = Math.min(vitesseMax * (1 + boost), vitesseMax * 1.3);
    }

    @Override
    public void freestyle() {
        // drift, donut...
    }
}
