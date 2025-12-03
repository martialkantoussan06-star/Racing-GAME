package com.racinggame;

import com.badlogic.gdx.math.Rectangle;
import java.util.ArrayList;
import java.util.List;

public class CollisionLayer {
    private List<Rectangle> walls;
    private List<Rectangle> roadTiles;
    private List<Rectangle> offroadTiles;
    
    public CollisionLayer() {
        walls = new ArrayList<>();
        roadTiles = new ArrayList<>();
        offroadTiles = new ArrayList<>();
    }
    
    public void addWall(Rectangle rect, String name) {
        walls.add(rect);
    }
    
    public void addRoadTile(Rectangle rect) {
        roadTiles.add(rect);
    }
    
    public void addOffroadTile(Rectangle rect) {
        offroadTiles.add(rect);
    }
    
    /**
     * Vérifie si une position est sur la route
     */
    public boolean isOnRoad(float x, float y) {
        for (Rectangle road : roadTiles) {
            if (road.contains(x, y)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Vérifie si une position est hors-piste
     */
    public boolean isOffRoad(float x, float y) {
        for (Rectangle offroad : offroadTiles) {
            if (offroad.contains(x, y)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Vérifie si une position heurte un mur
     */
    public boolean collidesWithWall(float x, float y, float width, float height) {
        Rectangle carBounds = new Rectangle(x, y, width, height);
        for (Rectangle wall : walls) {
            if (carBounds.overlaps(wall)) {
                return true;
            }
        }
        return false;
    }
    
    public List<Rectangle> getWalls() {
        return walls;
    }
    
    public List<Rectangle> getRoadTiles() {
        return roadTiles;
    }
    
    public List<Rectangle> getOffroadTiles() {
        return offroadTiles;
    }
}
