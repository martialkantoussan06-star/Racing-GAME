package com.racinggame.models;

import lombok.*;

import java.awt.*;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import com.racinggame.exceptions.CircuitException;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor @ToString
public class Circuit {
    private Long idCircuit;
    private String nomCircuit;
    private Long longueurMetres;
    private String meteo;
    private String periode;
    private List<Obstacle> obstacles = new ArrayList<>();
    private List<Point2D> checkpoints = new ArrayList<>();
    private Point2D positionDepart;
    private String tiledMapPath;  // chemin du fichier Tiled (.tmx) associé

    // Instance prédéfinie (statique, liée au fichier Tiled demandé)
    public static final Circuit circuit1;

    static {
        try {
            circuit1 = new Circuit();
            circuit1.setIdCircuit(1L);
            circuit1.setNomCircuit("Desert Dash");
            circuit1.setLongueurMetres(3000L);
            circuit1.setMeteo("Ensoleillé");
            circuit1.setPeriode("Jour");
            circuit1.setTiledMapPath("circuits/circuit1.tmx");
        } catch (CircuitException e) {
            throw new ExceptionInInitializerError("Erreur lors de l'initialisation du circuit prédéfini: " + e.getMessage());
        }
    }

    // Override setters pour valider les données
    public void setIdCircuit(Long idCircuit) throws CircuitException {
        if (idCircuit != null && idCircuit <= 0) {
            throw new CircuitException("L'ID du circuit doit être positif, reçu: " + idCircuit);
        }
        this.idCircuit = idCircuit;
    }

    public void setNomCircuit(String nomCircuit) throws CircuitException {
        if (nomCircuit == null || nomCircuit.trim().isEmpty()) {
            throw new CircuitException("Le nom du circuit ne peut pas être vide.");
        }
        this.nomCircuit = nomCircuit;
    }

    public void setLongueurMetres(Long longueurMetres) throws CircuitException {
        if (longueurMetres <= 0) {
            throw new CircuitException("La longueur du circuit doit être positive, reçue: " + longueurMetres);
        }
        this.longueurMetres = longueurMetres;
    }

    public void setMeteo(String meteo) throws CircuitException {
        if (meteo == null || meteo.trim().isEmpty()) {
            throw new CircuitException("La météo du circuit ne peut pas être vide.");
        }
        this.meteo = meteo;
    }

    public void setPeriode(String periode) throws CircuitException {
        if (periode == null || periode.trim().isEmpty()) {
            throw new CircuitException("La période du circuit ne peut pas être vide.");
        }
        this.periode = periode;
    }

    public void setTiledMapPath(String tiledMapPath) throws CircuitException {
        if (tiledMapPath == null || tiledMapPath.trim().isEmpty()) {
            throw new CircuitException("Le chemin de la carte Tiled ne peut pas être vide.");
        }
        if (!tiledMapPath.endsWith(".tmx")) {
            throw new CircuitException("Le fichier Tiled doit avoir l'extension .tmx, reçu: " + tiledMapPath);
        }
        this.tiledMapPath = tiledMapPath;
    }

    public void addObstacle(Obstacle obstacle) throws CircuitException {
        try {
            if (obstacle == null) {
                throw new CircuitException("L'obstacle ne peut pas être null.");
            }
            if (obstacles == null) {
                obstacles = new ArrayList<>();
            }
            obstacles.add(obstacle);
        } catch (Exception e) {
            throw new CircuitException("Erreur lors de l'ajout d'un obstacle: " + e.getMessage(), e);
        }
    }

    public void addCheckpoint(Point2D checkpoint) throws CircuitException {
        try {
            if (checkpoint == null) {
                throw new CircuitException("Le checkpoint ne peut pas être null.");
            }
            if (checkpoints == null) {
                checkpoints = new ArrayList<>();
            }
            checkpoints.add(checkpoint);
        } catch (Exception e) {
            throw new CircuitException("Erreur lors de l'ajout d'un checkpoint: " + e.getMessage(), e);
        }
    }

    public void setPositionDepart(Point2D positionDepart) throws CircuitException {
        try {
            if (positionDepart == null) {
                throw new CircuitException("La position de départ ne peut pas être null.");
            }
            this.positionDepart = positionDepart;
        } catch (Exception e) {
            throw new CircuitException("Erreur lors de la définition de la position de départ: " + e.getMessage(), e);
        }
    }
}
