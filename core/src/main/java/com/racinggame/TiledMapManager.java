package com.racinggame;

import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.MapObjects;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Rectangle;

public class TiledMapManager {
    private TiledMap tiledMap;
    private OrthogonalTiledMapRenderer mapRenderer;
    private CollisionLayer collisionLayer;
    
    private float tileWidth;
    private float tileHeight;
    private int mapWidth;
    private int mapHeight;
    
    public TiledMapManager(String mapPath) {
        // Charge la map Tiled
        tiledMap = new TmxMapLoader().load(mapPath);
        mapRenderer = new OrthogonalTiledMapRenderer(tiledMap);
        
        // Récupère les dimensions
        TiledMapTileLayer layer = (TiledMapTileLayer) tiledMap.getLayers().get(0);
        tileWidth = layer.getTileWidth();
        tileHeight = layer.getTileHeight();
        mapWidth = layer.getWidth();
        mapHeight = layer.getHeight();
        
        // Extrait les collisions
        collisionLayer = new CollisionLayer();
        extractCollisionData();
    }
    
    private void extractCollisionData() {
        // Parcourt tous les calques
        for (MapLayer layer : tiledMap.getLayers()) {
            String layerName = layer.getName().toLowerCase();
            
            // CALQUES DE TUILES (Road/OffRoad)
            if (layer instanceof TiledMapTileLayer) {
                TiledMapTileLayer tileLayer = (TiledMapTileLayer) layer;
                
                // Récupère les propriétés du calque
                String layerType = layer.getProperties().get("type", String.class);
                
                if (layerType != null) {
                    extractTileLayerCollisions(tileLayer, layerType);
                }
            }
            
            // CALQUES D'OBJETS (Walls/Obstacles)
            else {
                // Vérifie si c'est un calque de collision
                Boolean isCollision = layer.getProperties().get("collision", Boolean.class);
                
                if (isCollision != null && isCollision) {
                    extractObjectLayerCollisions(layer);
                }
            }
        }
        
        System.out.println("Collisions chargées:");
        System.out.println("- Murs: " + collisionLayer.getWalls().size());
        System.out.println("- Routes: " + collisionLayer.getRoadTiles().size());
        System.out.println("- Hors-piste: " + collisionLayer.getOffroadTiles().size());
    }
    
    private void extractTileLayerCollisions(TiledMapTileLayer tileLayer, String layerType) {
        // Parcourt toutes les tuiles du calque
        for (int x = 0; x < tileLayer.getWidth(); x++) {
            for (int y = 0; y < tileLayer.getHeight(); y++) {
                TiledMapTileLayer.Cell cell = tileLayer.getCell(x, y);
                
                if (cell != null && cell.getTile() != null) {
                    // Crée un rectangle de collision pour cette tuile
                    Rectangle tileBounds = new Rectangle(
                        x * tileWidth,
                        y * tileHeight,
                        tileWidth,
                        tileHeight
                    );
                    
                    // Ajoute selon le type
                    if ("road".equalsIgnoreCase(layerType)) {
                        collisionLayer.addRoadTile(tileBounds);
                    } else if ("offroad".equalsIgnoreCase(layerType)) {
                        collisionLayer.addOffroadTile(tileBounds);
                    }
                }
            }
        }
    }
    
    private void extractObjectLayerCollisions(MapLayer layer) {
        MapObjects objects = layer.getObjects();
        
        for (MapObject object : objects) {
            if (object instanceof RectangleMapObject) {
                RectangleMapObject rectObject = (RectangleMapObject) object;
                Rectangle rect = rectObject.getRectangle();
                
                String objectType = object.getProperties().get("type", String.class);
                String name = object.getName() != null ? object.getName() : "unnamed";
                
                // Ajoute comme mur
                collisionLayer.addWall(rect, name);
            }
        }
    }
    
    public void render(float cameraX, float cameraY, float viewportWidth, float viewportHeight) {
        mapRenderer.setView(
            null, // Camera
            cameraX, cameraY,
            viewportWidth, viewportHeight
        );
        mapRenderer.render();
    }
    
    public CollisionLayer getCollisionLayer() {
        return collisionLayer;
    }
    
    public float getMapWidth() {
        return mapWidth * tileWidth;
    }
    
    public float getMapHeight() {
        return mapHeight * tileHeight;
    }
    
    public void dispose() {
        tiledMap.dispose();
        mapRenderer.dispose();
    }
}
