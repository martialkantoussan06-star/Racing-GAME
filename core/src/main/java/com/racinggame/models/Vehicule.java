package com.racinggame.models;

import lombok.*;

import com.racinggame.exceptions.VehiculeException;

@Getter @NoArgsConstructor @AllArgsConstructor @ToString
public abstract class Vehicule {
    private Long idVehicule;
    private String nom;
    private String couleur;
    private int roues;

    protected double vitesse;
    protected double vitesseMax;
    private double acceleration;
    private double freinage;
    private double angle;

    public void accelerer() {
        vitesse = Math.min(vitesse + acceleration, vitesseMax);
    }

    public void freiner() {
        vitesse = Math.max(0, vitesse - freinage);
    }

    public void tourner(double angleDelta) {
        angle += angleDelta;
    }

    public void ralentirProgressivement(double friction) {
        if (vitesse > 0) {
            vitesse = Math.max(0, vitesse - friction);
        }
    }

    public void setIdVehicule(Long idVehicule) throws VehiculeException {
        if (idVehicule == null || idVehicule < 0) {
            throw new VehiculeException("idVehicule must be non-negative");
        }
        this.idVehicule = idVehicule;
    }

    public void setNom(String nom) throws VehiculeException {
        if (nom == null || nom.trim().isEmpty()) {
            throw new VehiculeException("nom must not be empty");
        }
        this.nom = nom;
    }

    public void setRoues(int roues) throws VehiculeException {
        if (roues < 0) {
            throw new VehiculeException("roues must be non-negative");
        }
        this.roues = roues;
    }

    public void setVitesseMax(double vitesseMax) throws VehiculeException {
        if (vitesseMax < 0) {
            throw new VehiculeException("vitesseMax must be non-negative");
        }
        this.vitesseMax = vitesseMax;
        if (vitesse > vitesseMax) {
            vitesse = vitesseMax;
        }
    }

    public void setAcceleration(double acceleration) throws VehiculeException {
        if (acceleration < 0) {
            throw new VehiculeException("acceleration must be non-negative");
        }
        this.acceleration = acceleration;
    }

    public void setFreinage(double freinage) throws VehiculeException {
        if (freinage < 0) {
            throw new VehiculeException("freinage must be non-negative");
        }
        this.freinage = freinage;
    }

    public abstract void freestyle();
}
