package com.racinggame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import java.util.ArrayList;
import java.util.List;

/**
 * Écran de sélection de voiture (affiche toutes les voitures disponibles).
 */
public class CarSelectionScreen {
    private BitmapFont font;
    private ShapeRenderer shapeRenderer;

    private List<Rectangle> carRects = new ArrayList<>();
    private List<String> carKeys = new ArrayList<>();
    private Rectangle continueButton;

    private String selected = null;

    private Runnable onContinue;
    private Runnable onBack;

    public CarSelectionScreen() {
        font = new BitmapFont();
        shapeRenderer = new ShapeRenderer();

        // Seulement 2 voitures spécifiques : rouge et jaune
        AssetManager am = AssetManager.getInstance();
        
        // Ajouter les voitures dans l'ordre voulu
        if (am.hasTexture("Car_1_01.png")) {
            carKeys.add("Car_1_01.png"); // Rouge
        }
        if (am.hasTexture("Car_3_01.png")) {
            carKeys.add("Car_3_01.png"); // Jaune
        }

        // Créer les rectangles pour chaque voiture
        float thumbW = 200f;
        float thumbH = 140f;
        float gap = 40f;
        float startX = (Gdx.graphics.getWidth() - (carKeys.size() * (thumbW + gap) - gap)) / 2f;
        float y = Gdx.graphics.getHeight() / 2f - thumbH / 2f;

        for (int i = 0; i < carKeys.size(); i++) {
            float x = startX + i * (thumbW + gap);
            carRects.add(new Rectangle(x, y, thumbW, thumbH));
        }

        float centerX = Gdx.graphics.getWidth() / 2f;
        continueButton = new Rectangle(centerX - 110f, 60f, 220f, 56f);
    }

    public void setOnContinue(Runnable r) { this.onContinue = r; }
    public void setOnBack(Runnable r) { this.onBack = r; }

    public String getSelected() { return selected; }

    public void render(SpriteBatch batch) {
        AssetManager am = AssetManager.getInstance();
        
        batch.end();
        shapeRenderer.setProjectionMatrix(batch.getProjectionMatrix());
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        // Dessiner les rectangles de fond et highlight
        float mx = Gdx.input.getX();
        float my = Gdx.graphics.getHeight() - Gdx.input.getY();

        for (int i = 0; i < carRects.size(); i++) {
            Rectangle rect = carRects.get(i);
            String key = carKeys.get(i);

            // Highlight si sélectionné
            if (key.equals(selected)) {
                shapeRenderer.setColor(1f, 1f, 0f, 0.7f);
                shapeRenderer.rect(rect.x - 6f, rect.y - 6f, rect.width + 12f, rect.height + 12f);
            }

            // Fond semi-transparent
            if (rect.contains(mx, my)) {
                shapeRenderer.setColor(0.3f, 0.3f, 0.3f, 0.5f);
            } else {
                shapeRenderer.setColor(0.2f, 0.2f, 0.2f, 0.3f);
            }
            shapeRenderer.rect(rect.x, rect.y, rect.width, rect.height);
        }

        // continue button
        if (continueButton.contains(mx, my)) {
            shapeRenderer.setColor(0.25f, 0.6f, 0.25f, 1f);
        } else {
            shapeRenderer.setColor(0.18f, 0.45f, 0.18f, 1f);
        }
        shapeRenderer.rect(continueButton.x, continueButton.y, continueButton.width, continueButton.height);

        shapeRenderer.end();

        batch.begin();

        // Dessiner les textures de voitures
        for (int i = 0; i < carRects.size(); i++) {
            Rectangle rect = carRects.get(i);
            String key = carKeys.get(i);
            
            if (am.hasTexture(key)) {
                Texture tex = am.getTexture(key);
                batch.draw(tex, rect.x, rect.y, rect.width, rect.height);
            }
        }

        drawCenteredText(batch, "Continuer", continueButton);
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
            float mx = Gdx.input.getX();
            float my = Gdx.graphics.getHeight() - Gdx.input.getY();
            
            for (int i = 0; i < carRects.size(); i++) {
                if (carRects.get(i).contains(mx, my)) {
                    selected = carKeys.get(i);
                    break;
                }
            }
            
            if (continueButton.contains(mx, my) && onContinue != null) {
                onContinue.run();
            }
        }
    }

    public void dispose() {
        font.dispose();
        shapeRenderer.dispose();
    }
}
