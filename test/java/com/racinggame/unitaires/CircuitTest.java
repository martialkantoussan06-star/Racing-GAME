package com.racinggame.unitaires;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.racinggame.exceptions.CircuitException;
import java.awt.geom.Point2D;
import com.racinggame.models.Circuit;
import com.racinggame.models.Obstacle;

import static org.assertj.core.api.Assertions.*;

class CircuitTest {
    private Circuit circuit;

    @BeforeEach
    void setUp() throws CircuitException {
        circuit = new Circuit();
        circuit.setIdCircuit(1L);
        circuit.setNomCircuit("Test Circuit");
        circuit.setLongueurMetres(5000L);
        circuit.setMeteo("Sunny");
        circuit.setTiledMapPath("circuits/test.tmx");
    }

    @Test
    void testCircuitInitialization() throws CircuitException {
        assertThat(circuit.getIdCircuit()).isEqualTo(1L);
        assertThat(circuit.getNomCircuit()).isEqualTo("Test Circuit");
        assertThat(circuit.getLongueurMetres()).isEqualTo(5000L);
    }

    @Test
    void testAddCheckpoint() throws CircuitException {
        Point2D.Double cp = new Point2D.Double(100, 200);
        circuit.addCheckpoint(cp);
        assertThat(circuit.getCheckpoints()).hasSize(1).contains(cp);
    }

    @Test
    void testAddObstacle() throws CircuitException {
        Obstacle obs = new Obstacle();
        obs.setIdObstacle(1L);
        obs.setType("cone");
        circuit.addObstacle(obs);
        assertThat(circuit.getObstacles()).hasSize(1).contains(obs);
    }

    @Test
    void testMultipleCheckpoints() throws CircuitException {
        circuit.addCheckpoint(new Point2D.Double(0, 0));
        circuit.addCheckpoint(new Point2D.Double(100, 100));
        circuit.addCheckpoint(new Point2D.Double(200, 200));
        assertThat(circuit.getCheckpoints()).hasSize(3);
    }

    @Test
    void testMultipleObstacles() throws CircuitException {
        Obstacle obs1 = new Obstacle();
        obs1.setIdObstacle(1L);
        Obstacle obs2 = new Obstacle();
        obs2.setIdObstacle(2L);
        circuit.addObstacle(obs1);
        circuit.addObstacle(obs2);
        assertThat(circuit.getObstacles()).hasSize(2);
    }

    @Test
    void testSetCircuitName() throws CircuitException {
        circuit.setNomCircuit("Monaco");
        assertThat(circuit.getNomCircuit()).isEqualTo("Monaco");
    }

    @Test
    void testSetWeather() throws CircuitException {
        circuit.setMeteo("Rainy");
        assertThat(circuit.getMeteo()).isEqualTo("Rainy");
    }

    @Test
    void testSetLength() throws CircuitException {
        circuit.setLongueurMetres(10000L);
        assertThat(circuit.getLongueurMetres()).isEqualTo(10000L);
    }

    @Test
    void testCheckpointRetrieval() throws CircuitException {
        Point2D.Double cp1 = new Point2D.Double(0, 0);
        Point2D.Double cp2 = new Point2D.Double(100, 100);
        circuit.addCheckpoint(cp1);
        circuit.addCheckpoint(cp2);
        assertThat(circuit.getCheckpoints().get(0)).isEqualTo(cp1);
        assertThat(circuit.getCheckpoints().get(1)).isEqualTo(cp2);
    }

    @Test
    void testEmptyCheckpoints() {
        assertThat(circuit.getCheckpoints()).isEmpty();
    }

    @Test
    void testEmptyObstacles() {
        assertThat(circuit.getObstacles()).isEmpty();
    }

    @Test
    void testCheckpointOrderPreserved() throws CircuitException {
        Point2D.Double cp1 = new Point2D.Double(0, 0);
        Point2D.Double cp2 = new Point2D.Double(500, 500);
        Point2D.Double cp3 = new Point2D.Double(1000, 1000);
        circuit.addCheckpoint(cp1);
        circuit.addCheckpoint(cp2);
        circuit.addCheckpoint(cp3);
        assertThat(circuit.getCheckpoints().get(0)).isEqualTo(cp1);
        assertThat(circuit.getCheckpoints().get(1)).isEqualTo(cp2);
        assertThat(circuit.getCheckpoints().get(2)).isEqualTo(cp3);
    }

    @Test
    void testInvalidIdThrowsException() {
        assertThatThrownBy(() -> circuit.setIdCircuit(-1L))
            .isInstanceOf(CircuitException.class);
    }

    @Test
    void testEmptyNameThrowsException() {
        assertThatThrownBy(() -> circuit.setNomCircuit(""))
            .isInstanceOf(CircuitException.class);
    }

    @Test
    void testNegativeLengthThrowsException() {
        assertThatThrownBy(() -> circuit.setLongueurMetres(-100L))
            .isInstanceOf(CircuitException.class);
    }

    @Test
    void testVeryShortCircuit() throws CircuitException {
        circuit.setLongueurMetres(100L);
        assertThat(circuit.getLongueurMetres()).isEqualTo(100L);
    }

    @Test
    void testVeryLongCircuit() throws CircuitException {
        circuit.setLongueurMetres(1000000L);
        assertThat(circuit.getLongueurMetres()).isEqualTo(1000000L);
    }

    @Test
    void testCircuitWithManyObstacles() throws CircuitException {
        for (int i = 0; i < 50; i++) {
            Obstacle obs = new Obstacle();
            obs.setIdObstacle((long) i);
            circuit.addObstacle(obs);
        }
        assertThat(circuit.getObstacles()).hasSize(50);
    }

    @Test
    void testCircuitWithManyCheckpoints() throws CircuitException {
        for (int i = 0; i < 100; i++) {
            circuit.addCheckpoint(new Point2D.Double(i * 100, i * 100));
        }
        assertThat(circuit.getCheckpoints()).hasSize(100);
    }

    @Test
    void testCircuitCheckpointAtOrigin() throws CircuitException {
        Point2D.Double origin = new Point2D.Double(0, 0);
        circuit.addCheckpoint(origin);
        assertThat(circuit.getCheckpoints().get(0)).isEqualTo(origin);
    }

    @Test
    void testCircuitCheckpointNegativeCoordinates() throws CircuitException {
        Point2D.Double negativePoint = new Point2D.Double(-1000, -500);
        circuit.addCheckpoint(negativePoint);
        assertThat(circuit.getCheckpoints().get(0)).isEqualTo(negativePoint);
    }

    @Test
    void testCircuitObstacleWithoutId() throws CircuitException {
        Obstacle obs = new Obstacle();
        obs.setType("wall");
        circuit.addObstacle(obs);
        assertThat(circuit.getObstacles()).contains(obs);
    }

    @Test
    void testCircuitChangeWeatherMultipleTimes() throws CircuitException {
        circuit.setMeteo("Sunny");
        assertThat(circuit.getMeteo()).isEqualTo("Sunny");
        circuit.setMeteo("Rainy");
        assertThat(circuit.getMeteo()).isEqualTo("Rainy");
        circuit.setMeteo("Snowy");
        assertThat(circuit.getMeteo()).isEqualTo("Snowy");
    }

    @Test
    void testCircuitIdIsPositive() throws CircuitException {
        circuit.setIdCircuit(Long.MAX_VALUE);
        assertThat(circuit.getIdCircuit()).isEqualTo(Long.MAX_VALUE);
    }

    @Test
    void testCircuitLengthIsPositive() throws CircuitException {
        circuit.setLongueurMetres(Long.MAX_VALUE);
        assertThat(circuit.getLongueurMetres()).isEqualTo(Long.MAX_VALUE);
    }

    @Test
    void testCircuitSingleCharacterName() throws CircuitException {
        circuit.setNomCircuit("A");
        assertThat(circuit.getNomCircuit()).isEqualTo("A");
    }

    @Test
    void testCircuitLongName() throws CircuitException {
        String longName = "A".repeat(1000);
        circuit.setNomCircuit(longName);
        assertThat(circuit.getNomCircuit()).isEqualTo(longName);
    }

    @Test
    void testCircuitWeatherUpdate() throws CircuitException {
        circuit.setMeteo("Stormy");
        assertThat(circuit.getMeteo()).isEqualTo("Stormy");
    }

    @Test
    void testCircuitTiledMapPathUpdate() throws CircuitException {
        circuit.setTiledMapPath("circuits/new_track.tmx");
        assertThat(circuit.getTiledMapPath()).isEqualTo("circuits/new_track.tmx");
    }

    @Test
    void testCircuitGetObstaclesReturnsModifiable() throws CircuitException {
        Obstacle obs1 = new Obstacle();
        obs1.setIdObstacle(1L);
        circuit.addObstacle(obs1);
        
        Obstacle obs2 = new Obstacle();
        obs2.setIdObstacle(2L);
        circuit.getObstacles().add(obs2);
        
        assertThat(circuit.getObstacles()).hasSize(2);
    }
}
