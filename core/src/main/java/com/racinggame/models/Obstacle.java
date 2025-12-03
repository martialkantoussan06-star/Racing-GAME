package com.racinggame.models;

import lombok.*;

import java.awt.*;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor @ToString
public class Obstacle {
    private Long idObstacle;
    private String type;      // mur, barrière, oil, sable...
    private Shape forme;         // polygone, rectangle...
}
