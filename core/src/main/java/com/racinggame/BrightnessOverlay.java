package com.racinggame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

/**
 * Classe pour appliquer un effet de luminosité sur l'écran
 */
public class BrightnessOverlay {
    private ShapeRenderer shapeRenderer;
    private Settings settings;
    
    public BrightnessOverlay() {
        shapeRenderer = new ShapeRenderer();
        settings = Settings.getInstance();
    }
    
    /**
     * Applique l'effet de luminosité sur l'écran
     * @param batch Le SpriteBatch du jeu
     */
    public void apply(SpriteBatch batch) {
        float brightness = settings.getBrightness();
        
        // Si luminosité = 1.0, pas besoin d'overlay
        if (Math.abs(brightness - 1.0f) < 0.01f) {
            return;
        }
        
        batch.end();
        
        // Activer le blending pour l'overlay
        Gdx.gl.glEnable(GL20.GL_BLEND);
        Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
        
        shapeRenderer.setProjectionMatrix(batch.getProjectionMatrix());
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        
        if (brightness < 1.0f) {
            // Assombrir: overlay noir avec alpha
            float darkness = (1.0f - brightness) * 0.7f; // 0 à 0.35 alpha
            shapeRenderer.setColor(0f, 0f, 0f, darkness);
        } else {
            // Éclaircir: overlay blanc avec alpha
            float lightness = (brightness - 1.0f) * 0.5f; // 0 à 0.25 alpha
            shapeRenderer.setColor(1f, 1f, 1f, lightness);
        }
        
        shapeRenderer.rect(0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        shapeRenderer.end();
        
        batch.begin();
    }
    
    public void dispose() {
        shapeRenderer.dispose();
    }
}
