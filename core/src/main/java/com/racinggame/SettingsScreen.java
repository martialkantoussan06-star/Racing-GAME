package com.racinggame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;

/**
 * Écran des paramètres du jeu
 */
public class SettingsScreen {
    private BitmapFont font;
    private BitmapFont titleFont;
    private ShapeRenderer shapeRenderer;
    
    private Settings settings;
    private AudioManager audioManager;
    
    // Boutons
    private Rectangle backButton;
    private Rectangle musicToggleButton;
    private Rectangle soundToggleButton;
    private Rectangle difficultyButton;
    private Rectangle fullscreenButton;
    
    // Sliders
    private Rectangle musicVolumeSlider;
    private Rectangle musicVolumeHandle;
    private Rectangle soundVolumeSlider;
    private Rectangle soundVolumeHandle;
    private Rectangle brightnessSlider;
    private Rectangle brightnessHandle;
    
    private boolean draggingMusicSlider = false;
    private boolean draggingSoundSlider = false;
    private boolean draggingBrightnessSlider = false;
    
    // Dimensions relatives (pourcentages de l'écran)
    private static final float BUTTON_WIDTH_RATIO = 0.15f;  // 15% de la largeur
    private static final float BUTTON_HEIGHT_RATIO = 0.07f; // 7% de la hauteur
    private static final float SLIDER_WIDTH_RATIO = 0.23f;  // 23% de la largeur
    private static final float SLIDER_HEIGHT_RATIO = 0.014f; // 1.4% de la hauteur
    private static final float HANDLE_SIZE_RATIO = 0.015f;   // 1.5% de la largeur
    private static final float PANEL_WIDTH_RATIO = 0.62f;    // 62% de la largeur
    private static final float PANEL_HEIGHT_RATIO = 0.83f;   // 83% de la hauteur
    
    private Runnable onBack;

    public SettingsScreen() {
        font = new BitmapFont();
        font.setColor(Color.WHITE);
        
        titleFont = new BitmapFont();
        titleFont.setColor(Color.YELLOW);
        titleFont.getData().setScale(1.5f);
        
        shapeRenderer = new ShapeRenderer();
        
        settings = Settings.getInstance();
        audioManager = AudioManager.getInstance();
        
        initializeButtons();
    }
    
    private void initializeButtons() {
        float screenW = Gdx.graphics.getWidth();
        float screenH = Gdx.graphics.getHeight();
        float centerX = screenW / 2f;
        
        // Calcul des dimensions adaptatives
        float buttonWidth = screenW * BUTTON_WIDTH_RATIO;
        float buttonHeight = screenH * BUTTON_HEIGHT_RATIO;
        float sliderWidth = screenW * SLIDER_WIDTH_RATIO;
        float sliderHeight = screenH * SLIDER_HEIGHT_RATIO;
        float handleSize = screenW * HANDLE_SIZE_RATIO;
        
        // Position du bouton retour (en bas)
        backButton = new Rectangle(centerX - buttonWidth / 2f, 
                                    screenH * 0.07f, 
                                    buttonWidth, 
                                    buttonHeight);
        
        // Calcul des positions verticales (espacées proportionnellement)
        float panelTop = screenH * 0.88f;
        float spacing = screenH * 0.08f;
        
        // Boutons de toggle (côté droit)
        float toggleX = centerX + screenW * 0.05f;
        float toggleWidth = screenW * 0.12f;
        float toggleHeight = screenH * 0.055f;
        
        musicToggleButton = new Rectangle(toggleX, panelTop - spacing * 1.5f, toggleWidth, toggleHeight);
        soundToggleButton = new Rectangle(toggleX, panelTop - spacing * 2.3f, toggleWidth, toggleHeight);
        difficultyButton = new Rectangle(toggleX, panelTop - spacing * 3.1f, toggleWidth + screenW * 0.03f, toggleHeight);
        fullscreenButton = new Rectangle(toggleX, panelTop - spacing * 3.9f, toggleWidth + screenW * 0.03f, toggleHeight);
        
        // Sliders (centrés)
        float sliderX = centerX - sliderWidth / 2f;
        musicVolumeSlider = new Rectangle(sliderX, panelTop - spacing * 4.8f, sliderWidth, sliderHeight);
        soundVolumeSlider = new Rectangle(sliderX, panelTop - spacing * 5.4f, sliderWidth, sliderHeight);
        brightnessSlider = new Rectangle(sliderX, panelTop - spacing * 6.0f, sliderWidth, sliderHeight);
        
        updateSliderHandles();
    }
    
    private void updateSliderHandles() {
        float handleSize = Gdx.graphics.getWidth() * HANDLE_SIZE_RATIO;
        
        float musicPos = musicVolumeSlider.x + (settings.getMusicVolume() * musicVolumeSlider.width);
        musicVolumeHandle = new Rectangle(musicPos - handleSize / 2f, 
                                          musicVolumeSlider.y - handleSize / 2f + musicVolumeSlider.height / 2f,
                                          handleSize, handleSize);
        
        float soundPos = soundVolumeSlider.x + (settings.getSoundVolume() * soundVolumeSlider.width);
        soundVolumeHandle = new Rectangle(soundPos - handleSize / 2f,
                                          soundVolumeSlider.y - handleSize / 2f + soundVolumeSlider.height / 2f,
                                          handleSize, handleSize);
        
        // Luminosité: convertir de 0.5-1.5 à 0.0-1.0 pour le slider
        float brightnessNormalized = (settings.getBrightness() - 0.5f) / 1.0f;
        float brightnessPos = brightnessSlider.x + (brightnessNormalized * brightnessSlider.width);
        brightnessHandle = new Rectangle(brightnessPos - handleSize / 2f,
                                         brightnessSlider.y - handleSize / 2f + brightnessSlider.height / 2f,
                                         handleSize, handleSize);
    }
    
    public void setOnBack(Runnable callback) {
        this.onBack = callback;
    }
    
    public void render(SpriteBatch batch) {
        float screenW = Gdx.graphics.getWidth();
        float screenH = Gdx.graphics.getHeight();
        
        // Recalculer les positions
        initializeButtons();
        
        // Mettre à jour la projection matrix
        batch.getProjectionMatrix().setToOrtho2D(0, 0, screenW, screenH);
        
        batch.end();
        shapeRenderer.setProjectionMatrix(batch.getProjectionMatrix());
        
        // Fond
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(0.1f, 0.1f, 0.15f, 1f);
        shapeRenderer.rect(0, 0, screenW, screenH);
        
        // Panneau de paramètres (responsive)
        float panelWidth = screenW * PANEL_WIDTH_RATIO;
        float panelHeight = screenH * PANEL_HEIGHT_RATIO;
        shapeRenderer.setColor(0.15f, 0.15f, 0.2f, 0.9f);
        shapeRenderer.rect(screenW / 2f - panelWidth / 2f, screenH * 0.08f, panelWidth, panelHeight);
        
        // Bouton Retour
        drawButton(backButton, 0.6f, 0.2f, 0.2f);
        
        // Boutons de toggle
        drawButton(musicToggleButton, settings.isMusicEnabled() ? 0.2f : 0.5f, 
                  settings.isMusicEnabled() ? 0.6f : 0.2f, 0.2f);
        drawButton(soundToggleButton, settings.isSoundEnabled() ? 0.2f : 0.5f,
                  settings.isSoundEnabled() ? 0.6f : 0.2f, 0.2f);
        drawButton(difficultyButton, 0.3f, 0.4f, 0.6f);
        drawButton(fullscreenButton, settings.isFullscreen() ? 0.2f : 0.5f,
                  settings.isFullscreen() ? 0.6f : 0.2f, 0.2f);
        
        // Sliders
        shapeRenderer.setColor(0.3f, 0.3f, 0.3f, 1f);
        shapeRenderer.rect(musicVolumeSlider.x, musicVolumeSlider.y, 
                          musicVolumeSlider.width, musicVolumeSlider.height);
        shapeRenderer.rect(soundVolumeSlider.x, soundVolumeSlider.y,
                          soundVolumeSlider.width, soundVolumeSlider.height);
        shapeRenderer.rect(brightnessSlider.x, brightnessSlider.y,
                          brightnessSlider.width, brightnessSlider.height);
        
        // Poignées des sliders
        shapeRenderer.setColor(0.8f, 0.8f, 0.2f, 1f);
        shapeRenderer.rect(musicVolumeHandle.x, musicVolumeHandle.y,
                          musicVolumeHandle.width, musicVolumeHandle.height);
        shapeRenderer.rect(soundVolumeHandle.x, soundVolumeHandle.y,
                          soundVolumeHandle.width, soundVolumeHandle.height);
        shapeRenderer.rect(brightnessHandle.x, brightnessHandle.y,
                          brightnessHandle.width, brightnessHandle.height);
        
        shapeRenderer.end();
        
        batch.begin();
        
        // Adapter la taille du titre
        float titleScale = Math.min(2.0f, screenW / 640f);
        titleFont.getData().setScale(titleScale);
        
        // Titre
        drawCenteredText(batch, titleFont, "PARAMÈTRES", screenW / 2f, screenH * 0.94f);
        
        // Adapter la taille du texte
        float textScale = Math.min(1.2f, screenW / 960f);
        font.getData().setScale(textScale);
        
        // Calculer les positions des labels (côté gauche)
        float labelX = screenW / 2f - panelWidth / 2f + screenW * 0.04f;
        float panelTop = screenH * 0.88f;
        float spacing = screenH * 0.08f;
        
        // Labels des paramètres
        font.draw(batch, "Musique:", labelX, panelTop - spacing * 1.4f);
        font.draw(batch, "Sons:", labelX, panelTop - spacing * 2.2f);
        font.draw(batch, "Difficulté IA:", labelX, panelTop - spacing * 3.0f);
        font.draw(batch, "Plein écran:", labelX, panelTop - spacing * 3.8f);
        font.draw(batch, "Volume Musique:", labelX, panelTop - spacing * 4.7f);
        font.draw(batch, "Volume Sons:", labelX, panelTop - spacing * 5.3f);
        font.draw(batch, "Luminosité:", labelX, panelTop - spacing * 5.9f);
        
        // Valeurs des boutons
        drawCenteredText(batch, font, settings.isMusicEnabled() ? "ON" : "OFF", 
                        musicToggleButton.x + musicToggleButton.width / 2f,
                        musicToggleButton.y + musicToggleButton.height / 2f + musicToggleButton.height * 0.1f);
        drawCenteredText(batch, font, settings.isSoundEnabled() ? "ON" : "OFF",
                        soundToggleButton.x + soundToggleButton.width / 2f,
                        soundToggleButton.y + soundToggleButton.height / 2f + soundToggleButton.height * 0.1f);
        drawCenteredText(batch, font, settings.getAiDifficultyText(),
                        difficultyButton.x + difficultyButton.width / 2f,
                        difficultyButton.y + difficultyButton.height / 2f + difficultyButton.height * 0.1f);
        drawCenteredText(batch, font, settings.isFullscreen() ? "ON" : "OFF",
                        fullscreenButton.x + fullscreenButton.width / 2f,
                        fullscreenButton.y + fullscreenButton.height / 2f + fullscreenButton.height * 0.1f);
        
        // Valeurs des sliders (à droite des sliders)
        float valueX = musicVolumeSlider.x + musicVolumeSlider.width + screenW * 0.02f;
        font.draw(batch, String.format("%.0f%%", settings.getMusicVolume() * 100),
                 valueX, panelTop - spacing * 4.7f);
        font.draw(batch, String.format("%.0f%%", settings.getSoundVolume() * 100),
                 valueX, panelTop - spacing * 5.3f);
        font.draw(batch, String.format("%.0f%%", settings.getBrightness() * 100),
                 valueX, panelTop - spacing * 5.9f);
        
        // Texte du bouton retour
        drawCenteredText(batch, font, "Retour", 
                        backButton.x + backButton.width / 2f,
                        backButton.y + backButton.height / 2f + backButton.height * 0.1f);
        
        // Instructions (en bas)
        font.getData().setScale(textScale * 0.7f);
        font.setColor(0.7f, 0.7f, 0.7f, 1f);
        drawCenteredText(batch, font, "Cliquez sur les boutons pour modifier les paramètres",
                        screenW / 2f, screenH * 0.04f);
        
        // Restaurer l'échelle et la couleur
        font.getData().setScale(1f);
        font.setColor(Color.WHITE);
        titleFont.getData().setScale(1.5f);
    }
    
    private void drawButton(Rectangle button, float r, float g, float b) {
        float mouseX = Gdx.input.getX();
        float mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();
        
        if (button.contains(mouseX, mouseY)) {
            shapeRenderer.setColor(r + 0.2f, g + 0.2f, b + 0.2f, 1f);
        } else {
            shapeRenderer.setColor(r, g, b, 1f);
        }
        shapeRenderer.rect(button.x, button.y, button.width, button.height);
    }
    
    private void drawCenteredText(SpriteBatch batch, BitmapFont font, String text, float centerX, float centerY) {
        GlyphLayout layout = new GlyphLayout(font, text);
        font.draw(batch, text, centerX - layout.width / 2f, centerY);
    }
    
    public void update() {
        float mouseX = Gdx.input.getX();
        float mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();
        
        // Gestion des sliders
        if (Gdx.input.isTouched()) {
            if (draggingMusicSlider || musicVolumeHandle.contains(mouseX, mouseY)) {
                draggingMusicSlider = true;
                float newVolume = (mouseX - musicVolumeSlider.x) / musicVolumeSlider.width;
                settings.setMusicVolume(Math.max(0f, Math.min(1f, newVolume)));
                audioManager.updateMusicVolume();
                updateSliderHandles();
            }
            
            if (draggingSoundSlider || soundVolumeHandle.contains(mouseX, mouseY)) {
                draggingSoundSlider = true;
                float newVolume = (mouseX - soundVolumeSlider.x) / soundVolumeSlider.width;
                settings.setSoundVolume(Math.max(0f, Math.min(1f, newVolume)));
                updateSliderHandles();
            }
            
            if (draggingBrightnessSlider || brightnessHandle.contains(mouseX, mouseY)) {
                draggingBrightnessSlider = true;
                float sliderValue = (mouseX - brightnessSlider.x) / brightnessSlider.width;
                sliderValue = Math.max(0f, Math.min(1f, sliderValue));
                // Convertir de 0.0-1.0 à 0.5-1.5
                float newBrightness = 0.5f + (sliderValue * 1.0f);
                settings.setBrightness(newBrightness);
                updateSliderHandles();
            }
        } else {
            draggingMusicSlider = false;
            draggingSoundSlider = false;
            draggingBrightnessSlider = false;
        }
        
        // Gestion des clics sur les boutons
        if (Gdx.input.justTouched()) {
            if (backButton.contains(mouseX, mouseY)) {
                settings.saveSettings();
                System.out.println("Retour au menu, paramètres sauvegardés");
                if (onBack != null) {
                    onBack.run();
                }
            } else if (musicToggleButton.contains(mouseX, mouseY)) {
                settings.setMusicEnabled(!settings.isMusicEnabled());
                audioManager.updateMusicVolume();
                System.out.println("Musique: " + (settings.isMusicEnabled() ? "ON" : "OFF"));
            } else if (soundToggleButton.contains(mouseX, mouseY)) {
                settings.setSoundEnabled(!settings.isSoundEnabled());
                System.out.println("Sons: " + (settings.isSoundEnabled() ? "ON" : "OFF"));
            } else if (difficultyButton.contains(mouseX, mouseY)) {
                int newDifficulty = (settings.getAiDifficulty() + 1) % 3;
                settings.setAiDifficulty(newDifficulty);
                System.out.println("Difficulté IA: " + settings.getAiDifficultyText());
            } else if (fullscreenButton.contains(mouseX, mouseY)) {
                settings.setFullscreen(!settings.isFullscreen());
                if (settings.isFullscreen()) {
                    Gdx.graphics.setFullscreenMode(Gdx.graphics.getDisplayMode());
                } else {
                    Gdx.graphics.setWindowedMode(1280, 720);
                }
                System.out.println("Plein écran: " + (settings.isFullscreen() ? "ON" : "OFF"));
            }
        }
    }
    
    public void dispose() {
        font.dispose();
        titleFont.dispose();
        shapeRenderer.dispose();
    }
}
