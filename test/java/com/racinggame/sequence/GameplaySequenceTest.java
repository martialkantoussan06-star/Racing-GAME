package com.racinggame.sequence;

import com.racinggame.models.*;
import com.racinggame.exceptions.VehiculeException;
import com.racinggame.exceptions.CircuitException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.awt.geom.Point2D;

import static org.assertj.core.api.Assertions.*;

class GameplaySequenceTest {
    private Pilote pilote;
    private Voiture voiture;
    private Circuit circuit;
    private Course course;

    @BeforeEach
    void setUp() throws VehiculeException, CircuitException {
        voiture = new Voiture();
        voiture.setIdVehicule(1L);
        voiture.setNom("Test Car");
        voiture.setRoues(4);
        voiture.setVitesseMax(350.0);
        voiture.setAcceleration(10.0);
        voiture.setFreinage(5.0);

        pilote = new Pilote();
        pilote.setId(1L);
        pilote.setNom("TestDriver");
        pilote.setVehicule(voiture);

        circuit = new Circuit();
        circuit.setIdCircuit(1L);
        circuit.setNomCircuit("Test Track");
        circuit.setLongueurMetres(5891L);
        circuit.setMeteo("Sunny");
        circuit.setTiledMapPath("circuits/test.tmx");
        circuit.addCheckpoint(new Point2D.Double(0, 0));
        circuit.addCheckpoint(new Point2D.Double(1000, 500));
        circuit.addCheckpoint(new Point2D.Double(2000, 2000));

        course = new Course();
        course.setIdCourse(1L);
        course.setCircuit(circuit);
        course.getPilotes().add(pilote);
    }

    @Test
    void testRaceStart() {
        assertThat(voiture.getVitesse()).isEqualTo(0.0);
        course.commencer();
        assertThat(course.estEnCours()).isTrue();
    }

    @Test
    void testAcceleration() throws VehiculeException {
        voiture.accelerer();
        assertThat(voiture.getVitesse()).isGreaterThan(0);
    }

    @Test
    void testBraking() throws VehiculeException {
        voiture.setAcceleration(20.0);
        voiture.accelerer();
        double speedBefore = voiture.getVitesse();
        voiture.freiner();
        assertThat(voiture.getVitesse()).isLessThan(speedBefore);
    }

    @Test
    void testSteering() throws VehiculeException {
        voiture.tourner(45.0);
        assertThat(voiture.getAngle()).isEqualTo(45.0);
    }

    @Test
    void testMaxSpeedEnforcement() throws VehiculeException {
        for (int i = 0; i < 1000; i++) {
            voiture.accelerer();
        }
        assertThat(voiture.getVitesse()).isLessThanOrEqualTo(350.0);
    }

    @Test
    void testMinSpeedEnforcement() throws VehiculeException {
        for (int i = 0; i < 1000; i++) {
            voiture.freiner();
        }
        assertThat(voiture.getVitesse()).isGreaterThanOrEqualTo(0.0);
    }

    @Test
    void testLapProgression() {
        course.commencer();
        assertThat(course.getTourActuel()).isEqualTo(1);
        course.finTour();
        assertThat(course.getTourActuel()).isEqualTo(2);
        course.finTour();
        assertThat(course.getTourActuel()).isEqualTo(3);
        course.finTour();
        assertThat(course.getEtat()).isEqualTo(Course.Etat.TERMINEE);
    }

    @Test
    void testCheckpointProgression() {
        assertThat(circuit.getCheckpoints()).hasSize(3);
        assertThat(circuit.getCheckpoints().get(0)).isEqualTo(new Point2D.Double(0, 0));
    }

    @Test
    void testCompleteGameplaySequence() throws VehiculeException {
        course.commencer();
        voiture.accelerer();
        voiture.tourner(90.0);
        voiture.freiner();
        course.finTour();
        assertThat(course.getTourActuel()).isEqualTo(2);
    }

    @Test
    void testRaceWithMultipleLaps() throws VehiculeException {
        course.commencer();
        for (int lap = 0; lap < 3; lap++) {
            voiture.setAcceleration(15.0);
            for (int i = 0; i < 10; i++) {
                voiture.accelerer();
            }
            voiture.tourner(90.0);
            voiture.setFreinage(8.0);
            voiture.freiner();
            course.finTour();
        }
        assertThat(course.getEtat()).isEqualTo(Course.Etat.TERMINEE);
    }

    @Test
    void testRacePauseResume() {
        course.commencer();
        assertThat(course.estEnCours()).isTrue();
        course.pause();
        assertThat(course.estEnPause()).isTrue();
        course.reprendre();
        assertThat(course.estEnCours()).isTrue();
    }
}
