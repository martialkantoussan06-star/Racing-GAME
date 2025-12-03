package com.racinggame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import java.util.HashMap;
import java.util.Map;

/**
 * Gestionnaire audio singleton pour la musique et les effets sonores
 */
public class AudioManager {
    private static AudioManager instance;
    
    private Music backgroundMusic;
    private Map<String, Sound> sounds;
    private Settings settings;
    
    private AudioManager() {
        sounds = new HashMap<>();
        settings = Settings.getInstance();
        loadAudio();
    }
    
    public static AudioManager getInstance() {
        if (instance == null) {
            instance = new AudioManager();
        }
        return instance;
    }
    
    /**
     * Charge tous les fichiers audio
     */
    private void loadAudio() {
        try {
            // Charger la musique de fond
            if (Gdx.files.internal("music/background.mp3").exists()) {
                backgroundMusic = Gdx.audio.newMusic(Gdx.files.internal("music/background.mp3"));
                backgroundMusic.setLooping(true);
                System.out.println("Musique de fond chargée: background.mp3");
            } else if (Gdx.files.internal("music/background.ogg").exists()) {
                backgroundMusic = Gdx.audio.newMusic(Gdx.files.internal("music/background.ogg"));
                backgroundMusic.setLooping(true);
                System.out.println("Musique de fond chargée: background.ogg");
            } else {
                System.out.println("ATTENTION: Aucune musique de fond trouvée dans assets/music/");
                System.out.println("Formats supportés: .mp3, .ogg");
                System.out.println("Ajoutez un fichier 'background.mp3' ou 'background.ogg' dans assets/music/");
            }
            
            // Charger les effets sonores (à ajouter selon vos besoins)
            loadSoundIfExists("engine", "sounds/engine.wav");
            loadSoundIfExists("crash", "sounds/crash.wav");
            
            // Charger les sons de victoire et défaite (mp3)
            loadSoundIfExists("victory", "sounds/victory.mp3");
            loadSoundIfExists("defeat", "sounds/defeat.mp3");
            
        } catch (Exception e) {
            System.err.println("Erreur lors du chargement de l'audio: " + e.getMessage());
        }
    }
    
    /**
     * Charge un effet sonore s'il existe
     */
    private void loadSoundIfExists(String name, String path) {
        try {
            if (Gdx.files.internal(path).exists()) {
                sounds.put(name, Gdx.audio.newSound(Gdx.files.internal(path)));
                System.out.println("Son chargé: " + name + " (" + path + ")");
            }
        } catch (Exception e) {
            System.out.println("Impossible de charger le son: " + path);
        }
    }
    
    /**
     * Démarre la musique de fond
     */
    public void playBackgroundMusic() {
        if (backgroundMusic != null && settings.isMusicEnabled()) {
            if (!backgroundMusic.isPlaying()) {
                backgroundMusic.setVolume(settings.getMusicVolume());
                backgroundMusic.play();
                System.out.println("Musique démarrée (volume: " + settings.getMusicVolume() + ")");
            }
        }
    }
    
    /**
     * Arrête la musique de fond
     */
    public void stopBackgroundMusic() {
        if (backgroundMusic != null && backgroundMusic.isPlaying()) {
            backgroundMusic.stop();
            System.out.println("Musique arrêtée");
        }
    }
    
    /**
     * Met en pause la musique de fond
     */
    public void pauseBackgroundMusic() {
        if (backgroundMusic != null && backgroundMusic.isPlaying()) {
            backgroundMusic.pause();
        }
    }
    
    /**
     * Reprend la musique de fond
     */
    public void resumeBackgroundMusic() {
        if (backgroundMusic != null && settings.isMusicEnabled()) {
            backgroundMusic.play();
        }
    }
    
    /**
     * Met à jour le volume de la musique
     */
    public void updateMusicVolume() {
        if (backgroundMusic != null) {
            backgroundMusic.setVolume(settings.getMusicVolume());
            
            if (settings.isMusicEnabled() && !backgroundMusic.isPlaying()) {
                backgroundMusic.play();
            } else if (!settings.isMusicEnabled() && backgroundMusic.isPlaying()) {
                backgroundMusic.stop();
            }
        }
    }
    
    /**
     * Joue un effet sonore
     */
    public void playSound(String soundName) {
        if (settings.isSoundEnabled() && sounds.containsKey(soundName)) {
            sounds.get(soundName).play(settings.getSoundVolume());
        }
    }
    
    /**
     * Libère toutes les ressources audio
     */
    public void dispose() {
        if (backgroundMusic != null) {
            backgroundMusic.dispose();
        }
        for (Sound sound : sounds.values()) {
            sound.dispose();
        }
        sounds.clear();
        System.out.println("Ressources audio libérées");
    }
    
    /**
     * Vérifie si la musique est en cours de lecture
     */
    public boolean isMusicPlaying() {
        return backgroundMusic != null && backgroundMusic.isPlaying();
    }
}
