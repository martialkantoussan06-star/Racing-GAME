package com.racinggame.integration;

import com.racinggame.models.*;
import com.racinggame.exceptions.VehiculeException;
import com.racinggame.exceptions.CircuitException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.awt.geom.Point2D;

import static org.assertj.core.api.Assertions.*;

class RaceIntegrationTest {
    private Pilote pilote1;
    private Pilote pilote2;
    private Voiture voiture1;
    private Voiture voiture2;
    private Circuit circuit;
    private Course course;

    @BeforeEach
    void setUp() throws VehiculeException, CircuitException {
        voiture1 = new Voiture();
        voiture1.setIdVehicule(1L);
        voiture1.setNom("Car 1");
        voiture1.setRoues(4);
        voiture1.setVitesseMax(300.0);
        voiture1.setAcceleration(15.0);
        voiture1.setFreinage(8.0);

        voiture2 = new Voiture();
        voiture2.setIdVehicule(2L);
        voiture2.setNom("Car 2");
        voiture2.setRoues(4);
        voiture2.setVitesseMax(280.0);
        voiture2.setAcceleration(12.0);
        voiture2.setFreinage(7.0);

        pilote1 = new Pilote();
        pilote1.setId(1L);
        pilote1.setNom("Pilot1");
        pilote1.setVehicule(voiture1);

        pilote2 = new Pilote();
        pilote2.setId(2L);
        pilote2.setNom("Pilot2");
        pilote2.setVehicule(voiture2);

        circuit = new Circuit();
        circuit.setIdCircuit(1L);
        circuit.setNomCircuit("Test Circuit");
        circuit.setLongueurMetres(3340L);
        circuit.setMeteo("Sunny");
        circuit.setTiledMapPath("circuits/test.tmx");
        circuit.addCheckpoint(new Point2D.Double(0, 0));
        circuit.addCheckpoint(new Point2D.Double(1000, 500));

        Obstacle obs = new Obstacle();
        obs.setIdObstacle(1L);
        obs.setType("cone");
        circuit.addObstacle(obs);

        course = new Course();
        course.setIdCourse(1L);
        course.setCircuit(circuit);
        course.getPilotes().add(pilote1);
        course.getPilotes().add(pilote2);
    }

    @Test
    void testMultiplePilotesInCourse() {
        assertThat(course.getPilotes()).hasSize(2);
        assertThat(course.getPilotes()).contains(pilote1, pilote2);
    }

    @Test
    void testCircuitWithObstacles() {
        assertThat(circuit.getObstacles()).hasSize(1);
        assertThat(circuit.getObstacles().get(0).getType()).isEqualTo("cone");
    }

    @Test
    void testCircuitWithCheckpoints() {
        assertThat(circuit.getCheckpoints()).hasSize(2);
    }

    @Test
    void testRaceDataIntegrity() {
        assertThat(course.getCircuit()).isEqualTo(circuit);
        assertThat(course.getPilotes()).contains(pilote1, pilote2);
        assertThat(pilote1.getVehicule()).isEqualTo(voiture1);
        assertThat(pilote2.getVehicule()).isEqualTo(voiture2);
    }

    @Test
    void testVehicleProperties() {
        assertThat(voiture1.getNom()).isEqualTo("Car 1");
        assertThat(voiture1.getVitesseMax()).isEqualTo(300.0);
        assertThat(voiture2.getNom()).isEqualTo("Car 2");
        assertThat(voiture2.getVitesseMax()).isEqualTo(280.0);
    }

    @Test
    void testMultipleVehiclesAcceleration() throws VehiculeException {
        voiture1.accelerer();
        voiture2.accelerer();
        assertThat(voiture1.getVitesse()).isGreaterThan(voiture2.getVitesse());
    }

    @Test
    void testCourseStateManagement() {
        assertThat(course.getEtat()).isEqualTo(Course.Etat.PAS_DEMARREE);
        course.commencer();
        assertThat(course.getEtat()).isEqualTo(Course.Etat.EN_COURS);
        course.pause();
        assertThat(course.getEtat()).isEqualTo(Course.Etat.EN_PAUSE);
    }

    @Test
    void testCircuitLengthIntegration() {
        assertThat(circuit.getLongueurMetres()).isEqualTo(3340L);
        assertThat(course.getCircuit().getLongueurMetres()).isEqualTo(3340L);
    }

    @Test
    void testPiloteVehiculeBinding() throws VehiculeException {
        assertThat(pilote1.getVehicule()).isEqualTo(voiture1);
        Voiture newVoiture = new Voiture();
        newVoiture.setIdVehicule(99L);
        pilote1.setVehicule(newVoiture);
        assertThat(pilote1.getVehicule().getIdVehicule()).isEqualTo(99L);
    }

    @Test
    void testCompleteRaceIntegration() throws VehiculeException {
        course.commencer();
        voiture1.accelerer();
        voiture2.accelerer();
        voiture1.tourner(45.0);
        voiture1.freiner();
        course.finTour();
        assertThat(course.getTourActuel()).isEqualTo(2);
    }

    @Test
    void testRaceWithAllComponents() throws VehiculeException {
        course.commencer();
        voiture1.accelerer();
        voiture2.accelerer();
        voiture1.tourner(90.0);
        voiture1.freiner();
        voiture2.tourner(45.0);
        course.finTour();
        assertThat(course.getTourActuel()).isEqualTo(2);
    }
}
