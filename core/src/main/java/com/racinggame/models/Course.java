package com.racinggame.models;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @ToString
public class Course {

    private Long idCourse;
    private Circuit circuit;
    private List<Pilote> pilotes = new ArrayList<>();

    private int tourActuel = 0;
    private int toursTotal = 3;

    public enum Etat {
        PAS_DEMARREE,
        EN_COURS,
        EN_PAUSE,
        TERMINEE
    }

    private Etat etat = Etat.PAS_DEMARREE;

    // Commencer la course
    public void commencer() {
        if (etat == Etat.PAS_DEMARREE) {
            etat = Etat.EN_COURS;
            tourActuel = 1;
            System.out.println("Course commencée");
        }
    }

    // Mettre en pause la course
    public void pause() {
        if (etat == Etat.EN_COURS) {
            etat = Etat.EN_PAUSE;
            System.out.println("Course en pause");
        }
    }

    // Reprendre la course
    public void reprendre() {
        if (etat == Etat.EN_PAUSE) {
            etat = Etat.EN_COURS;
            System.out.println("Course reprise");
        }
    }

    // Fin d'un tour
    public void finTour() {
        if (etat != Etat.EN_COURS) return;

        if (tourActuel < toursTotal) {
            tourActuel++;
        } else {
            etat = Etat.TERMINEE;
            System.out.println("Course terminée");
        }
    }

    public boolean estEnCours() { return etat == Etat.EN_COURS; }
    public boolean estEnPause() { return etat == Etat.EN_PAUSE; }
}
