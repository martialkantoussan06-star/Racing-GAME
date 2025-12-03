package com.racinggame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;

/**
 * Classe singleton pour gérer les paramètres du jeu
 */
public class Settings {
    private static Settings instance;
    private Preferences prefs;
    
    // Paramètres audio
    private float musicVolume = 0.5f;
    private float soundVolume = 0.7f;
    private boolean musicEnabled = true;
    private boolean soundEnabled = true;
    
    // Paramètres gameplay
    private int aiDifficulty = 1; // 0=Facile, 1=Moyen, 2=Difficile
    private float carSpeedMultiplier = 1.0f;
    private boolean collisionsEnabled = true;
    
    // Paramètres graphiques
    private boolean fullscreen = false;
    private float brightness = 1.0f;  // 0.5f à 1.5f (50% à 150%)
    
    private Settings() {
        prefs = Gdx.app.getPreferences("RacingGameSettings");
        loadSettings();
    }
    
    public static Settings getInstance() {
        if (instance == null) {
            instance = new Settings();
        }
        return instance;
    }
    
    /**
     * Charge les paramètres sauvegardés
     */
    public void loadSettings() {
        musicVolume = prefs.getFloat("musicVolume", 0.5f);
        soundVolume = prefs.getFloat("soundVolume", 0.7f);
        musicEnabled = prefs.getBoolean("musicEnabled", true);
        soundEnabled = prefs.getBoolean("soundEnabled", true);
        aiDifficulty = prefs.getInteger("aiDifficulty", 1);
        carSpeedMultiplier = prefs.getFloat("carSpeedMultiplier", 1.0f);
        collisionsEnabled = prefs.getBoolean("collisionsEnabled", true);
        fullscreen = prefs.getBoolean("fullscreen", false);
        brightness = prefs.getFloat("brightness", 1.0f);
        
        System.out.println("=== Paramètres chargés ===");
        System.out.println("Volume musique: " + musicVolume);
        System.out.println("Volume sons: " + soundVolume);
        System.out.println("Difficulté IA: " + aiDifficulty);
        System.out.println("Luminosité: " + brightness);
    }
    
    /**
     * Sauvegarde les paramètres
     */
    public void saveSettings() {
        prefs.putFloat("musicVolume", musicVolume);
        prefs.putFloat("soundVolume", soundVolume);
        prefs.putBoolean("musicEnabled", musicEnabled);
        prefs.putBoolean("soundEnabled", soundEnabled);
        prefs.putInteger("aiDifficulty", aiDifficulty);
        prefs.putFloat("carSpeedMultiplier", carSpeedMultiplier);
        prefs.putBoolean("collisionsEnabled", collisionsEnabled);
        prefs.putBoolean("fullscreen", fullscreen);
        prefs.putFloat("brightness", brightness);
        prefs.flush();
        
        System.out.println("=== Paramètres sauvegardés ===");
    }
    
    // Getters et setters
    public float getMusicVolume() { return musicVolume; }
    public void setMusicVolume(float volume) { 
        this.musicVolume = Math.max(0f, Math.min(1f, volume));
    }
    
    public float getSoundVolume() { return soundVolume; }
    public void setSoundVolume(float volume) { 
        this.soundVolume = Math.max(0f, Math.min(1f, volume));
    }
    
    public boolean isMusicEnabled() { return musicEnabled; }
    public void setMusicEnabled(boolean enabled) { 
        this.musicEnabled = enabled;
    }
    
    public boolean isSoundEnabled() { return soundEnabled; }
    public void setSoundEnabled(boolean enabled) { 
        this.soundEnabled = enabled;
    }
    
    public int getAiDifficulty() { return aiDifficulty; }
    public void setAiDifficulty(int difficulty) { 
        this.aiDifficulty = Math.max(0, Math.min(2, difficulty));
    }
    
    public String getAiDifficultyText() {
        switch (aiDifficulty) {
            case 0: return "Facile";
            case 1: return "Moyen";
            case 2: return "Difficile";
            default: return "Moyen";
        }
    }
    
    public float getAiSpeedMultiplier() {
        switch (aiDifficulty) {
            case 0: return 0.5f;  // Facile: IA à 50% de la vitesse du joueur
            case 1: return 0.7f;  // Moyen: IA à 70%
            case 2: return 0.9f;  // Difficile: IA à 90%
            default: return 0.7f;
        }
    }
    
    public float getCarSpeedMultiplier() { return carSpeedMultiplier; }
    public void setCarSpeedMultiplier(float multiplier) { 
        this.carSpeedMultiplier = Math.max(0.5f, Math.min(2.0f, multiplier));
    }
    
    public boolean isCollisionsEnabled() { return collisionsEnabled; }
    public void setCollisionsEnabled(boolean enabled) { 
        this.collisionsEnabled = enabled;
    }
    
    public boolean isFullscreen() { return fullscreen; }
    public void setFullscreen(boolean fullscreen) { 
        this.fullscreen = fullscreen;
    }
    
    public float getBrightness() { return brightness; }
    public void setBrightness(float brightness) { 
        this.brightness = Math.max(0.5f, Math.min(1.5f, brightness));
    }
}
