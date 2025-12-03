package com.racinggame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.ObjectMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * AssetManager personnalisé pour charger et gérer les textures du jeu.
 * Charge toutes les images depuis le dossier craftpix de manière automatique.
 */
public class AssetManager {
    private ObjectMap<String, Texture> textures;
    private static AssetManager instance;

    private AssetManager() {
        textures = new ObjectMap<>();
    }

    public static AssetManager getInstance() {
        if (instance == null) {
            instance = new AssetManager();
        }
        return instance;
    }

    /**
     * Charge toutes les images PNG d'un répertoire donné de manière récursive.
     */
    public void loadTexturesFromDirectory(String dirPath) {
        FileHandle dir = Gdx.files.internal(dirPath);
        if (dir.exists() && dir.isDirectory()) {
            loadTexturesRecursive(dir, "");
        } else {
            System.out.println("Répertoire non trouvé : " + dirPath);
        }
    }

    private void loadTexturesRecursive(FileHandle dir, String prefix) {
        FileHandle[] files = dir.list();
        for (FileHandle file : files) {
            if (file.isDirectory()) {
                // Charger récursivement dans les sous-dossiers
                loadTexturesRecursive(file, prefix + file.name() + "/");
            } else if (file.name().endsWith(".png")) {
                String key = prefix + file.name();
                try {
                    Texture texture = new Texture(file);
                    textures.put(key, texture);
                    System.out.println("Chargé : " + key);
                } catch (Exception e) {
                    System.err.println("Erreur lors du chargement de " + key + " : " + e.getMessage());
                }
            }
        }
    }

    /**
     * Récupère une texture par sa clé.
     */
    public Texture getTexture(String key) {
        Texture texture = textures.get(key);
        if (texture == null) {
            System.err.println("Texture non trouvée : " + key);
        }
        return texture;
    }

    /**
     * Vérifie si une texture existe.
     */
    public boolean hasTexture(String key) {
        return textures.containsKey(key);
    }

    /**
     * Retourne une liste de toutes les clés de textures chargées.
     */
    public List<String> getAllKeys() {
        List<String> keys = new ArrayList<>();
        for (String key : textures.keys()) {
            keys.add(key);
        }
        Collections.sort(keys);
        return keys;
    }

    /**
     * Charge une texture unique par chemin.
     */
    public Texture loadTexture(String path) {
        if (textures.containsKey(path)) {
            return textures.get(path);
        }
        try {
            Texture texture = new Texture(Gdx.files.internal(path));
            textures.put(path, texture);
            System.out.println("Chargé : " + path);
            return texture;
        } catch (Exception e) {
            System.err.println("Erreur lors du chargement de " + path + " : " + e.getMessage());
            return null;
        }
    }

    /**
     * Libère toutes les ressources (appeler avant la fermeture du jeu).
     */
    public void dispose() {
        for (Texture texture : textures.values()) {
            if (texture != null) {
                texture.dispose();
            }
        }
        textures.clear();
    }

    /**
     * Affiche la liste de toutes les textures chargées (pour debug).
     */
    public void printLoadedTextures() {
        System.out.println("=== Textures chargées ===");
        List<String> keys = getAllKeys();
        for (String key : keys) {
            System.out.println("  - " + key);
        }
        System.out.println("Total : " + keys.size());
    }
}
