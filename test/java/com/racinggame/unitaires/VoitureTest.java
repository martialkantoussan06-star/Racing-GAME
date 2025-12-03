package com.racinggame.unitaires;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.racinggame.exceptions.VehiculeException;
import com.racinggame.models.Voiture;

import static org.assertj.core.api.Assertions.*;

class VoitureTest {
    private Voiture voiture;

    @BeforeEach
    void setUp() throws VehiculeException {
        voiture = new Voiture();
        voiture.setIdVehicule(2L);
        voiture.setNom("Sporty");
        voiture.setVitesseMax(300.0);
        voiture.setTextureKey("Car_test.png");
    }

    @Test
    void testVoitureInitialization() {
        assertThat(voiture.getIdVehicule()).isEqualTo(2L);
        assertThat(voiture.getNom()).isEqualTo("Sporty");
    }

    @Test
    void testBoostEffect() throws VehiculeException {
        voiture.setBoost(0.5);
        voiture.setAcceleration(50.0);
        voiture.accelerer();
        assertThat(voiture.getBoost()).isEqualTo(0.5);
    }

    @Test
    void testFreestyleToggle() throws VehiculeException {
        voiture.freestyle();
    }

    @Test
    void testTextureKeyNotNull() {
        assertThat(voiture.getTextureKey()).isNotNull();
    }

    @Test
    void testVoitureRespectsMaxSpeed() throws VehiculeException {
        voiture.setVitesseMax(120.0);
        voiture.setAcceleration(1000.0);
        voiture.accelerer();
        assertThat(voiture.getVitesse()).isLessThanOrEqualTo(120.0);
    }
}
