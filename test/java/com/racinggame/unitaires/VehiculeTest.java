package com.racinggame.unitaires;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.racinggame.exceptions.VehiculeException;
import com.racinggame.models.Vehicule;
import com.racinggame.models.Voiture;

import static org.assertj.core.api.Assertions.*;

class VehiculeTest {
    private Vehicule vehicule;

    @BeforeEach
    void setUp() throws VehiculeException {
        vehicule = new Voiture();
        vehicule.setIdVehicule(1L);
        vehicule.setNom("Test Car");
        vehicule.setVitesseMax(200.0);
        vehicule.setAcceleration(10.0);
        vehicule.setFreinage(5.0);
    }

    @Test
    void testInitialization() {
        assertThat(vehicule.getIdVehicule()).isEqualTo(1L);
        assertThat(vehicule.getNom()).isEqualTo("Test Car");
    }

    @Test
    void testAcceleration() throws VehiculeException {
        double before = vehicule.getVitesse();
        vehicule.accelerer();
        assertThat(vehicule.getVitesse()).isGreaterThanOrEqualTo(before);
    }

    @Test
    void testBraking() throws VehiculeException {
        vehicule.accelerer();
        double vBefore = vehicule.getVitesse();
        vehicule.freiner();
        assertThat(vehicule.getVitesse()).isLessThanOrEqualTo(vBefore);
    }

    @Test
    void testTurn() throws VehiculeException {
        double before = vehicule.getAngle();
        vehicule.tourner(15.0);
        assertThat(vehicule.getAngle()).isNotEqualTo(before);
    }

    @Test
    void testGradualSlowDown() throws VehiculeException {
        vehicule.setAcceleration(50.0);
        vehicule.accelerer();
        double vBefore = vehicule.getVitesse();
        vehicule.ralentirProgressivement(5.0);
        assertThat(vehicule.getVitesse()).isLessThan(vBefore);
    }

    @Test
    void testSettersValidation() {
        assertThatThrownBy(() -> vehicule.setVitesseMax(-1.0)).isInstanceOf(VehiculeException.class);
        assertThatThrownBy(() -> vehicule.setAcceleration(-0.5)).isInstanceOf(VehiculeException.class);
    }

    @Test
    void testFrictionReducesSpeed() throws VehiculeException {
        vehicule.setVitesseMax(120.0);
        vehicule.setAcceleration(50.0);
        vehicule.accelerer();
        double vBefore = vehicule.getVitesse();
        vehicule.ralentirProgressivement(10.0);
        assertThat(vehicule.getVitesse()).isLessThanOrEqualTo(vBefore);
    }

    @Test
    void testIdValidation() {
        assertThatThrownBy(() -> vehicule.setIdVehicule(-5L)).isInstanceOf(VehiculeException.class);
    }

    @Test
    void testNameValidation() {
        assertThatThrownBy(() -> vehicule.setNom("")).isInstanceOf(VehiculeException.class);
    }

    @Test
    void testBoost() throws VehiculeException {
        if (vehicule instanceof Voiture) {
            Voiture v = (Voiture) vehicule;
            v.setBoost(0.5);
            assertThat(v.getBoost()).isEqualTo(0.5);
        }
    }

    @Test
    void testMultipleAccelerations() throws VehiculeException {
        vehicule.setAcceleration(10.0);
        vehicule.accelerer();
        vehicule.setAcceleration(20.0);
        vehicule.accelerer();
        assertThat(vehicule.getVitesse()).isGreaterThanOrEqualTo(0.0);
    }

    @Test
    void testAngleWrapAround() throws VehiculeException {
        double before = vehicule.getAngle();
        vehicule.tourner(370.0);
        assertThat(vehicule.getAngle()).isNotEqualTo(before);
    }

    @Test
    void testVitesseDoesNotExceedMax() throws VehiculeException {
        vehicule.setVitesseMax(50.0);
        vehicule.setAcceleration(1000.0);
        vehicule.accelerer();
        assertThat(vehicule.getVitesse()).isLessThanOrEqualTo(50.0);
    }

    @Test
    void testFreelanceBehaviour() throws VehiculeException {
        if (vehicule instanceof Voiture) {
            Voiture v = (Voiture) vehicule;
            v.freestyle();
        }
    }
}
