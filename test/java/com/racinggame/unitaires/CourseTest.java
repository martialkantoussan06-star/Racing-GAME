package com.racinggame.unitaires;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.racinggame.exceptions.VehiculeException;
import com.racinggame.models.Course;
import com.racinggame.models.Circuit;
import com.racinggame.models.Pilote;
import com.racinggame.models.Voiture;

import static org.assertj.core.api.Assertions.*;

class CourseTest {
    private Course course;

    @BeforeEach
    void setUp() throws com.racinggame.exceptions.CircuitException {
        course = new Course();
        Circuit circuit = new Circuit();
        circuit.setIdCircuit(1L);
        circuit.setNomCircuit("Test Circuit");
        circuit.setLongueurMetres(1000L);
        course.setCircuit(circuit);
    }

    @Test
    void testCourseStartStop() throws Exception {
        Pilote p = new Pilote();
        Voiture v = new Voiture();
        v.setIdVehicule(3L);
        p.setVehicule(v);
        course.getPilotes().add(p);
        course.commencer();
        assertThat(course.estEnCours()).isTrue();
        course.pause();
        assertThat(course.estEnPause()).isTrue();
        course.reprendre();
        assertThat(course.estEnPause()).isFalse();
    }

    @Test
    void testMultiplePilotes() {
        for (int i = 0; i < 5; i++) {
            Pilote p = new Pilote();
            p.setNom("P" + i);
            course.getPilotes().add(p);
        }
        assertThat(course.getPilotes()).hasSize(5);
    }

    @Test
    void testLapProgression() throws Exception {
        Pilote p = new Pilote();
        Voiture v = new Voiture();
        v.setIdVehicule(4L);
        p.setVehicule(v);
        course.getPilotes().add(p);
        course.commencer();
        int initial = course.getTourActuel();
        course.finTour();
        assertThat(course.getTourActuel()).isGreaterThanOrEqualTo(initial);
    }

    @Test
    void testSetToursTotal() {
        course.setToursTotal(10);
        assertThat(course.getToursTotal()).isEqualTo(10);
    }

    @Test
    void testCourseHasCircuit() {
        assertThat(course.getCircuit()).isNotNull();
    }

    @Test
    void testAddingPiloteWithoutVehiculeIsAllowed() {
        Pilote p = new Pilote();
        course.getPilotes().add(p);
        assertThat(course.getPilotes()).contains(p);
    }
}
