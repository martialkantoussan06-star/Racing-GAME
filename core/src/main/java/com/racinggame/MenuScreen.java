package com.racinggame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;

/**
 * Écran de menu principal avec boutons Commencer, Paramètres et Quitter.
 */
public class MenuScreen {
    private BitmapFont font;
    private ShapeRenderer shapeRenderer;
    
    private Rectangle startButton;
    private Rectangle settingsButton;
    private Rectangle quitButton;
    
    private static final float BUTTON_WIDTH = 200f;
    private static final float BUTTON_HEIGHT = 60f;
    private static final float BUTTON_SPACING = 20f;
    
    private Runnable onStart;
    private Runnable onSettings;
    private Runnable onQuit;

    public MenuScreen() {
        font = new BitmapFont();
        font.setColor(Color.WHITE);
        shapeRenderer = new ShapeRenderer();
        
        float centerX = Gdx.graphics.getWidth() / 2f - BUTTON_WIDTH / 2f;
        float startY = Gdx.graphics.getHeight() / 2f + 100f;
        
        startButton = new Rectangle(centerX, startY, BUTTON_WIDTH, BUTTON_HEIGHT);
        settingsButton = new Rectangle(centerX, startY - BUTTON_HEIGHT - BUTTON_SPACING, BUTTON_WIDTH, BUTTON_HEIGHT);
        quitButton = new Rectangle(centerX, startY - 2 * BUTTON_HEIGHT - 2 * BUTTON_SPACING, BUTTON_WIDTH, BUTTON_HEIGHT);
    }
    
    public void setOnStart(Runnable callback) {
        this.onStart = callback;
    }
    
    public void setOnSettings(Runnable callback) {
        this.onSettings = callback;
    }
    
    public void setOnQuit(Runnable callback) {
        this.onQuit = callback;
    }
    
    public void render(SpriteBatch batch) {
        // Recalculer les positions des boutons en fonction de la taille actuelle de la fenêtre
        float screenW = Gdx.graphics.getWidth();
        float screenH = Gdx.graphics.getHeight();
        float centerX = screenW / 2f - BUTTON_WIDTH / 2f;
        float startY = screenH / 2f + 100f;
        
        startButton.set(centerX, startY, BUTTON_WIDTH, BUTTON_HEIGHT);
        settingsButton.set(centerX, startY - BUTTON_HEIGHT - BUTTON_SPACING, BUTTON_WIDTH, BUTTON_HEIGHT);
        quitButton.set(centerX, startY - 2 * BUTTON_HEIGHT - 2 * BUTTON_SPACING, BUTTON_WIDTH, BUTTON_HEIGHT);
        
        // Mettre à jour la projection matrix pour la nouvelle taille de fenêtre
        batch.getProjectionMatrix().setToOrtho2D(0, 0, screenW, screenH);
        
        batch.end();
        shapeRenderer.setProjectionMatrix(batch.getProjectionMatrix());
        
        // Fond de couleur
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(0.15f, 0.15f, 0.2f, 1f);
        shapeRenderer.rect(0, 0, screenW, screenH);
        
        // Bouton Commencer
        if (startButton.contains(Gdx.input.getX(), screenH - Gdx.input.getY())) {
            shapeRenderer.setColor(0.3f, 0.7f, 0.3f, 1f);
        } else {
            shapeRenderer.setColor(0.2f, 0.5f, 0.2f, 1f);
        }
        shapeRenderer.rect(startButton.x, startButton.y, startButton.width, startButton.height);
        
        // Bouton Paramètres
        if (settingsButton.contains(Gdx.input.getX(), screenH - Gdx.input.getY())) {
            shapeRenderer.setColor(0.3f, 0.5f, 0.8f, 1f);
        } else {
            shapeRenderer.setColor(0.2f, 0.3f, 0.6f, 1f);
        }
        shapeRenderer.rect(settingsButton.x, settingsButton.y, settingsButton.width, settingsButton.height);
        
        // Bouton Quitter
        if (quitButton.contains(Gdx.input.getX(), screenH - Gdx.input.getY())) {
            shapeRenderer.setColor(0.8f, 0.3f, 0.3f, 1f);
        } else {
            shapeRenderer.setColor(0.6f, 0.2f, 0.2f, 1f);
        }
        shapeRenderer.rect(quitButton.x, quitButton.y, quitButton.width, quitButton.height);
        
        shapeRenderer.end();
        
        batch.begin();
        
        // Texte des boutons
        font.setColor(Color.WHITE);
        drawCenteredText(batch, "Commencer", startButton);
        drawCenteredText(batch, "Paramètres", settingsButton);
        drawCenteredText(batch, "Quitter", quitButton);
    }
    
    private void drawCenteredText(SpriteBatch batch, String text, Rectangle button) {
        GlyphLayout glyphLayout = new GlyphLayout();
        glyphLayout.setText(font, text);
        float x = button.x + (button.width - glyphLayout.width) / 2f;
        float y = button.y + (button.height + glyphLayout.height) / 2f;
        font.draw(batch, glyphLayout, x, y);
    }
    
    public void update() {
        if (Gdx.input.justTouched()) {
            float mouseX = Gdx.input.getX();
            float mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();
            
            if (startButton.contains(mouseX, mouseY) && onStart != null) {
                System.out.println("Bouton Commencer cliqué");
                onStart.run();
            } else if (settingsButton.contains(mouseX, mouseY) && onSettings != null) {
                System.out.println("Bouton Paramètres cliqué");
                onSettings.run();
            } else if (quitButton.contains(mouseX, mouseY) && onQuit != null) {
                System.out.println("Bouton Quitter cliqué");
                onQuit.run();
            }
        }
    }
    
    public void dispose() {
        font.dispose();
        shapeRenderer.dispose();
    }
}
