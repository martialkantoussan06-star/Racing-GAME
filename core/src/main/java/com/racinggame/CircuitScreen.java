package com.racinggame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;

/**
 * Écran affichant le circuit avec les boutons Continuer et Quitter.
 */
public class CircuitScreen {
    private BitmapFont font;
    private ShapeRenderer shapeRenderer;

    private Rectangle continueButton;
    private Rectangle quitButton;
    private Texture circuitTexture;

    private static final float BUTTON_WIDTH = 220f;
    private static final float BUTTON_HEIGHT = 56f;

    private Runnable onContinue;
    private Runnable onQuit;

    public CircuitScreen() {
        font = new BitmapFont();
        font.setColor(Color.WHITE);
        shapeRenderer = new ShapeRenderer();

        // Charger texture du circuit
        AssetManager am = AssetManager.getInstance();
        if (am.hasTexture("circuits/circuit1.png")) {
            circuitTexture = am.getTexture("circuits/circuit1.png");
        }

        float centerX = Gdx.graphics.getWidth() / 2f - BUTTON_WIDTH / 2f;
        float y = 60f;
        continueButton = new Rectangle(centerX, y, BUTTON_WIDTH, BUTTON_HEIGHT);
        quitButton = new Rectangle(centerX + BUTTON_WIDTH + 20f, y, BUTTON_WIDTH, BUTTON_HEIGHT);
    }

    public void setOnContinue(Runnable r) { this.onContinue = r; }
    public void setOnQuit(Runnable r) { this.onQuit = r; }

    public void render(SpriteBatch batch) {
        batch.end();
        shapeRenderer.setProjectionMatrix(batch.getProjectionMatrix());

        // dessiner le circuit ou un fond vert si pas de texture
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        if (circuitTexture == null) {
            shapeRenderer.setColor(0.08f, 0.5f, 0.08f, 1f);
            shapeRenderer.rect(20, 120, Gdx.graphics.getWidth() - 40, Gdx.graphics.getHeight() - 200);
        }

        // boutons
        if (continueButton.contains(Gdx.input.getX(), Gdx.graphics.getHeight() - Gdx.input.getY())) {
            shapeRenderer.setColor(0.25f, 0.6f, 0.25f, 1f);
        } else {
            shapeRenderer.setColor(0.18f, 0.45f, 0.18f, 1f);
        }
        shapeRenderer.rect(continueButton.x, continueButton.y, continueButton.width, continueButton.height);

        if (quitButton.contains(Gdx.input.getX(), Gdx.graphics.getHeight() - Gdx.input.getY())) {
            shapeRenderer.setColor(0.7f, 0.25f, 0.25f, 1f);
        } else {
            shapeRenderer.setColor(0.6f, 0.18f, 0.18f, 1f);
        }
        shapeRenderer.rect(quitButton.x, quitButton.y, quitButton.width, quitButton.height);

        shapeRenderer.end();

        batch.begin();
        
        // Dessiner la texture du circuit si disponible
        if (circuitTexture != null) {
            float circuitW = Gdx.graphics.getWidth() - 40;
            float circuitH = Gdx.graphics.getHeight() - 200;
            batch.draw(circuitTexture, 20, 120, circuitW, circuitH);
        }
        
        font.setColor(Color.WHITE);
        drawCenteredText(batch, "Continuer", continueButton);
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
            float mx = Gdx.input.getX();
            float my = Gdx.graphics.getHeight() - Gdx.input.getY();
            if (continueButton.contains(mx, my) && onContinue != null) {
                onContinue.run();
            } else if (quitButton.contains(mx, my) && onQuit != null) {
                onQuit.run();
            }
        }
    }

    public void dispose() {
        font.dispose();
        shapeRenderer.dispose();
    }
}
