package com.racinggame;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.racinggame.models.Course;

public class Main extends ApplicationAdapter {
    private SpriteBatch batch;
    private Texture image;
    private MenuScreen menuScreen;
    private SettingsScreen settingsScreen;

    private enum ScreenState { MENU, CIRCUIT, CAR_SELECTION, RACE, SETTINGS }
    private ScreenState screenState = ScreenState.MENU;

    private CircuitScreen circuitScreen;
    private CarSelectionScreen carSelectionScreen;
    private RaceScreen raceScreen;
    private AssetManager assetManager;
    private AudioManager audioManager;
    private Settings settings;
    private BrightnessOverlay brightnessOverlay;

    private Course course;

    @Override
    public void create() {
        batch = new SpriteBatch();
        image = new Texture("libgdx.png");

        // Initialiser les singletons
        assetManager = AssetManager.getInstance();
        settings = Settings.getInstance();
        audioManager = AudioManager.getInstance();
        brightnessOverlay = new BrightnessOverlay();
        
        // Charger depuis le dossier assets (ne pas mettre de string vide)
        assetManager.loadTexturesFromDirectory(".");
        assetManager.printLoadedTextures();

        // Démarrer la musique de fond
        audioManager.playBackgroundMusic();

        course = new Course(); // créer une course
        
        // Créer l'écran de paramètres
        settingsScreen = new SettingsScreen();
        settingsScreen.setOnBack(() -> {
            screenState = ScreenState.MENU;
            System.out.println("Retour au menu depuis les paramètres");
        });
        
        // Créer le menu principal
        menuScreen = new MenuScreen();
        menuScreen.setOnStart(() -> {
            screenState = ScreenState.CIRCUIT;
            if (circuitScreen == null) {
                circuitScreen = new CircuitScreen();
                circuitScreen.setOnContinue(() -> {
                    screenState = ScreenState.CAR_SELECTION;
                    if (carSelectionScreen == null) {
                        carSelectionScreen = new CarSelectionScreen();
                        carSelectionScreen.setOnContinue(() -> {
                            String selectedCar = carSelectionScreen.getSelected();
                            if (selectedCar == null) selectedCar = "Car_1_01.png"; // Rouge par défaut

                            raceScreen = new RaceScreen(selectedCar, course);
                            raceScreen.setOnStartRace(() -> System.out.println("Course démarrée"));
                            screenState = ScreenState.RACE;
                        });
                    }
                });
                circuitScreen.setOnQuit(() -> System.exit(0));
            }
        });
        menuScreen.setOnSettings(() -> {
            System.out.println("Ouverture des paramètres");
            screenState = ScreenState.SETTINGS;
        });
        menuScreen.setOnQuit(() -> {
            System.out.println("Fermeture du jeu");
            settings.saveSettings();
            System.exit(0);
        });
    }

    @Override
    public void render() {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
        batch.begin();

        switch (screenState) {
            case MENU:
                menuScreen.update();
                menuScreen.render(batch);
                break;
            case SETTINGS:
                if (settingsScreen != null) {
                    settingsScreen.update();
                    settingsScreen.render(batch);
                }
                break;
            case CIRCUIT:
                if (circuitScreen != null) {
                    circuitScreen.update();
                    circuitScreen.render(batch);
                }
                break;
            case CAR_SELECTION:
                if (carSelectionScreen != null) {
                    carSelectionScreen.update();
                    carSelectionScreen.render(batch);
                }
                break;
            case RACE:
                if (raceScreen != null) {
                    raceScreen.update();
                    raceScreen.render(batch);
                }
                break;
        }
        
        // Appliquer l'effet de luminosité sur tous les écrans
        brightnessOverlay.apply(batch);

        batch.end();
    }

    @Override
    public void dispose() {
        batch.dispose();
        image.dispose();
        if (menuScreen != null) menuScreen.dispose();
        if (settingsScreen != null) settingsScreen.dispose();
        if (circuitScreen != null) circuitScreen.dispose();
        if (carSelectionScreen != null) carSelectionScreen.dispose();
        if (raceScreen != null) raceScreen.dispose();
        if (brightnessOverlay != null) brightnessOverlay.dispose();
        assetManager.dispose();
        audioManager.dispose();
    }
}
