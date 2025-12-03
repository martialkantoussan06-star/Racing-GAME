package com.racinggame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.racinggame.models.Course;

public class RaceScreen {
    private BitmapFont font;
    private ShapeRenderer shapeRenderer;
    private Rectangle startButton;
    private Rectangle restartButton;
    private Rectangle quitButton;
    private String playerCar;
    private String aiCar = null;
    private Texture playerTexture = null;
    private Texture aiTexture = null;
    private Texture circuitTexture = null;
    private Texture playButtonTexture = null;
    private Texture pauseButtonTexture = null;
    private Texture replayButtonTexture = null;
    private Runnable onStartRace;
    private Course course;
    
    private Pixmap circuitPixmap;
    
    private float circuitOffsetX = 0f;
    private float circuitOffsetY = 0f;
    private static final float CIRCUIT_ZOOM = 2.0f;
    
    // Waypoints placés manuellement dans l'éditeur
    // Ces waypoints suivent le tracé complet du circuit
    private float[][] aiWaypoints = {
        {210.0f, 329.0f},
        {229.0f, 2815.7722f},
        {1196.0f, 2819.7722f},
        {1244.0f, 2603.7722f},
        {1711.7854f, 2579.7412f},
        {1780.7854f, 2267.7412f},
        {1799.7854f, 2131.7412f},
        {2322.7854f, 2142.7412f},
        {2420.804f, 1410.4694f},
        {2427.804f, 1244.2488f},
        {3067.804f, 1256.2488f},
        {3039.5867f, 2753.4336f},
        {5239.114f, 2749.4336f},
        {5351.114f, 1508.8938f},
        {4810.169f, 1421.8938f},
        {4763.169f, 1786.8938f},
        {3906.169f, 1777.8938f},
        {3964.1096f, 1005.8721f},
        {4183.1094f, 989.8721f},
        {4155.1094f, 588.8721f},
        {3972.1096f, 481.27173f},
        {3886.1096f, 263.27173f},
        {2194.0623f, 257.0f},
        {2161.0623f, 1027.3676f},
        {1716.0757f, 1027.3676f},
        {1768.0757f, 169.0f},
        {265.0f, 208.0f},
        {265.0f, 349.0f}
    };
    private int currentWaypoint = 0;
    
    // Positions de départ : côte à côte sur la ligne d'arrivée (près du premier waypoint)
    private float playerX = 330f;    // Joueur à droite
    private float playerY = 300f;    // Même ligne
    private float aiX = 230f;        // IA à gauche
    private float aiY = 300f;        // Même ligne
    
    private float playerAngle = 0f;  // Angle de rotation de la voiture du joueur
    private float aiAngle = 0f;      // Angle de rotation de l'IA
    
    private float carSpeed = 300f;
    
    // Gestion des tours et de la ligne d'arrivée
    private static final float FINISH_LINE_X = 280f;  // Position X de la ligne d'arrivée
    private static final float FINISH_LINE_Y = 300f;  // Position Y de la ligne d'arrivée
    private static final float FINISH_LINE_TOLERANCE = 100f;  // Distance pour détecter le passage
    private static final float START_ZONE_DISTANCE = 300f;  // Distance minimale pour considérer avoir quitté la zone de départ
    private boolean playerLeftStart = false;  // Le joueur a quitté la zone de départ
    private boolean aiLeftStart = false;  // L'IA a quitté la zone de départ
    private boolean playerFinished = false;
    private boolean aiFinished = false;
    private boolean raceEnded = false;
    private boolean playerWon = false;
    private Texture winTexture = null;
    private Texture loseTexture = null;
    private Texture closeButtonTexture = null;
    
    // Textures du compte à rebours
    private Texture countdown3Texture = null;
    private Texture countdown2Texture = null;
    private Texture countdown1Texture = null;
    private Texture countdown0Texture = null;
    
    // État du compte à rebours
    private boolean countdownActive = false;
    private float countdownTimer = 0f;
    private int currentCountdownNumber = 3;
    private static final float COUNTDOWN_DURATION_PER_NUMBER = 1.0f; // 1 seconde par numéro
    
    private Settings settings;
    private AudioManager audioManager;
    
    // Mode édition de waypoints
    private boolean waypointEditMode = false;
    private java.util.ArrayList<float[]> editableWaypoints = new java.util.ArrayList<>();
    private float editorCameraX = 1500f;  // Position X de la caméra en mode édition
    private float editorCameraY = 1500f;  // Position Y de la caméra en mode édition
    private static final float CAMERA_SPEED = 500f;  // Vitesse de déplacement de la caméra

    public RaceScreen(String playerCar, Course course) {
        this.playerCar = playerCar;
        this.course = course;
        font = new BitmapFont();
        shapeRenderer = new ShapeRenderer();
        
        // Charger les paramètres
        settings = Settings.getInstance();
        audioManager = AudioManager.getInstance();
        
       //sartButton = new Rectangle(Gdx.graphics.getWidth() - 140f, 20f, 120f, 48f);
        startButton = new Rectangle(Gdx.graphics.getWidth() - 140f, 20f, 120f, 48f);

        restartButton = new Rectangle(Gdx.graphics.getWidth() - 140f, 80f, 120f, 48f);
        quitButton = new Rectangle(Gdx.graphics.getWidth() - 140f, 140f, 120f, 48f);

        AssetManager am = AssetManager.getInstance();
        
        if (playerCar != null && am.hasTexture(playerCar)) {
            playerTexture = am.getTexture(playerCar);
        }
        
        if ("Car_1_01.png".equals(playerCar)) {
            aiCar = "Car_3_01.png";
        } else if ("Car_3_01.png".equals(playerCar)) {
            aiCar = "Car_1_01.png";
        } else {
            aiCar = "Car_3_01.png";
        }
        
        if (aiCar != null && am.hasTexture(aiCar)) {
            aiTexture = am.getTexture(aiCar);
        }
        
        if (am.hasTexture("circuits/circuit1sanscollision.png")) {
            circuitTexture = am.getTexture("circuits/circuit1sanscollision.png");
            circuitTexture.getTextureData().prepare();
            circuitPixmap = circuitTexture.getTextureData().consumePixmap();
        }
        
        // Charger les textures des boutons
        if (am.hasTexture("Play_BTN.png")) {
            playButtonTexture = am.getTexture("Play_BTN.png");
        }
        if (am.hasTexture("Pause_BTN.png")) {
            pauseButtonTexture = am.getTexture("Pause_BTN.png");
        }
        if (am.hasTexture("Replay_BTN.png")) {
            replayButtonTexture = am.getTexture("Replay_BTN.png");
        }
        if (am.hasTexture("Win.png")) {
            winTexture = am.getTexture("Win.png");
        }
        if (am.hasTexture("Lose.png")) {
            loseTexture = am.getTexture("Lose.png");
        }
        if (am.hasTexture("Close_BTN.png")) {
            closeButtonTexture = am.getTexture("Close_BTN.png");
        }
        
        // Charger les textures du compte à rebours
        if (am.hasTexture("3.png")) {
            countdown3Texture = am.getTexture("3.png");
        }
        if (am.hasTexture("2.png")) {
            countdown2Texture = am.getTexture("2.png");
        }
        if (am.hasTexture("1.png")) {
            countdown1Texture = am.getTexture("1.png");
        }
        if (am.hasTexture("0.png")) {
            countdown0Texture = am.getTexture("0.png");
        }
        
        System.out.println("=== RaceScreen DEBUG ===");
        System.out.println("Player car: " + playerCar + " -> texture: " + (playerTexture != null ? "OK" : "NULL"));
        System.out.println("AI car: " + aiCar + " -> texture: " + (aiTexture != null ? "OK" : "NULL"));
        System.out.println("Circuit texture: " + (circuitTexture != null ? "OK" : "NULL"));
        System.out.println("Circuit pixmap: " + (circuitPixmap != null ? "OK" : "NULL"));
        System.out.println("Play button: " + (playButtonTexture != null ? "OK" : "NULL"));
        System.out.println("Pause button: " + (pauseButtonTexture != null ? "OK" : "NULL"));
        System.out.println("Replay button: " + (replayButtonTexture != null ? "OK" : "NULL"));
        System.out.println("Win texture: " + (winTexture != null ? "OK" : "NULL"));
        System.out.println("Lose texture: " + (loseTexture != null ? "OK" : "NULL"));
        System.out.println("Close button: " + (closeButtonTexture != null ? "OK" : "NULL"));
        System.out.println("Position initiale joueur: (" + playerX + ", " + playerY + ")");
        System.out.println("Position initiale IA: (" + aiX + ", " + aiY + ")");
    }

    public void setOnStartRace(Runnable r) {
        this.onStartRace = r;
    }
    
    private boolean isOnRoad(float worldX, float worldY) {
        // Désactivé temporairement - on règlera les collisions plus tard
        return true;
    }

    public void render(SpriteBatch batch) {
        // Mettre à jour les positions des boutons en fonction de la taille actuelle de la fenêtre
        float screenW = Gdx.graphics.getWidth();
        float screenH = Gdx.graphics.getHeight();
        
        startButton.set(screenW - 140f, 20f, 120f, 48f);
        restartButton.set(screenW - 140f, 80f, 120f, 48f);
        quitButton.set(screenW - 140f, 140f, 120f, 48f);
        
        batch.end();
        shapeRenderer.setProjectionMatrix(batch.getProjectionMatrix());
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        if (circuitTexture == null) {
            shapeRenderer.setColor(0.12f, 0.12f, 0.12f, 1f);
            shapeRenderer.rect(20, 120, screenW - 40, screenH - 200);
        }

        shapeRenderer.end();
        batch.begin();
        
        if (circuitTexture != null) {
            float circuitOriginalW = 3200f;
            float circuitOriginalH = 1600f;
            float circuitDrawW = circuitOriginalW * CIRCUIT_ZOOM;
            float circuitDrawH = circuitOriginalH * CIRCUIT_ZOOM;
            
            // En mode édition, utiliser la caméra libre, sinon suivre le joueur
            if (waypointEditMode) {
                // Caméra libre en mode édition
                circuitOffsetX = editorCameraX - screenW / 2f;
                circuitOffsetY = editorCameraY - screenH / 2f;
            } else {
                // Position fixe de la voiture à l'écran (1/4 de la hauteur de l'écran)
                float fixedPlayerScreenY = screenH * 0.25f;
                
                // La caméra suit la voiture pour la garder à cette position fixe à l'écran
                circuitOffsetX = playerX - screenW / 2f;
                circuitOffsetY = playerY - fixedPlayerScreenY;
            }
            
            circuitOffsetX = Math.max(0f, Math.min(circuitOffsetX, circuitDrawW - screenW));
            circuitOffsetY = Math.max(0f, Math.min(circuitOffsetY, circuitDrawH - screenH));
            
            batch.draw(circuitTexture, -circuitOffsetX, -circuitOffsetY, circuitDrawW, circuitDrawH);
        
            float carW = 80f;
            float carH = 120f;
            // Position de la voiture sur l'écran (coordonnées relatives au circuit visible)
            float playerScreenX = playerX - circuitOffsetX - carW / 2f;
            float playerScreenY = playerY - circuitOffsetY - carH / 2f;
            float aiScreenX = aiX - circuitOffsetX - carW / 2f;
            float aiScreenY = aiY - circuitOffsetY - carH / 2f;
            
            if (playerTexture != null) {
                batch.draw(playerTexture,
                    playerScreenX, playerScreenY,
                    carW / 2f, carH / 2f,  // Point d'origine pour la rotation (centre)
                    carW, carH,
                    1f, 1f,
                    playerAngle,  // Angle de rotation
                    0, 0,
                    playerTexture.getWidth(), playerTexture.getHeight(),
                    false, false);
            }
            
            if (aiTexture != null) {
                batch.draw(aiTexture,
                    aiScreenX, aiScreenY,
                    carW / 2f, carH / 2f,  // Point d'origine pour la rotation (centre)
                    carW, carH,
                    1f, 1f,
                    aiAngle,  // Angle de rotation
                    0, 0,
                    aiTexture.getWidth(), aiTexture.getHeight(),
                    false, false);
            }
            
            // Afficher les waypoints en mode édition
            if (waypointEditMode) {
                batch.end();
                shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
                
                // Dessiner les waypoints et les lignes qui les relient
                for (int i = 0; i < editableWaypoints.size(); i++) {
                    float[] wp = editableWaypoints.get(i);
                    float wpScreenX = wp[0] - circuitOffsetX;
                    float wpScreenY = wp[1] - circuitOffsetY;
                    
                    // Dessiner le point
                    shapeRenderer.setColor(1f, 0f, 0f, 1f); // Rouge
                    shapeRenderer.circle(wpScreenX, wpScreenY, 8f);
                    
                    // Dessiner le numéro du waypoint
                    shapeRenderer.setColor(1f, 1f, 0f, 1f); // Jaune
                    shapeRenderer.circle(wpScreenX, wpScreenY, 4f);
                    
                    // Dessiner une ligne vers le waypoint suivant
                    if (i < editableWaypoints.size() - 1) {
                        float[] nextWp = editableWaypoints.get(i + 1);
                        float nextWpScreenX = nextWp[0] - circuitOffsetX;
                        float nextWpScreenY = nextWp[1] - circuitOffsetY;
                        
                        shapeRenderer.setColor(0f, 1f, 0f, 0.5f); // Vert semi-transparent
                        shapeRenderer.rectLine(wpScreenX, wpScreenY, nextWpScreenX, nextWpScreenY, 3f);
                    }
                }
                
                shapeRenderer.end();
                batch.begin();
                
                // Afficher les instructions en mode édition
                font.setColor(1f, 1f, 0f, 1f);
                font.draw(batch, "MODE ÉDITION - Waypoints: " + editableWaypoints.size(), 20, screenH - 20);
                font.draw(batch, "Flèches/ZQSD: déplacer | Clic: waypoint | E: exporter | X: effacer | W/F1: quitter", 20, screenH - 50);
                font.setColor(1f, 1f, 1f, 1f);
            }
            
            boolean onRoad = isOnRoad(playerX, playerY);
            String surfaceText = onRoad ? "SUR LA ROUTE" : "HORS ROUTE";
            font.setColor(onRoad ? 0f : 1f, onRoad ? 1f : 0f, 0f, 1f);
            font.draw(batch, surfaceText, 20, screenH - 40);
            font.setColor(1f, 1f, 1f, 1f);
        } else {
            drawText(batch, "Circuit non charge", 50, 300);
        }

        // Si la course est terminée, afficher Win/Lose et les boutons Recommencer/Close
        if (raceEnded) {
            // Afficher Win ou Lose au centre de l'écran
            Texture resultTexture = playerWon ? winTexture : loseTexture;
            if (resultTexture != null) {
                float resultW = 400f;
                float resultH = 200f;
                float resultX = (screenW - resultW) / 2f;
                float resultY = screenH / 2f;
                batch.draw(resultTexture, resultX, resultY, resultW, resultH);
            }
            
            // Afficher les boutons Recommencer et Close
            if (replayButtonTexture != null) {
                batch.draw(replayButtonTexture, restartButton.x, restartButton.y, restartButton.width, restartButton.height);
            }
            
            if (closeButtonTexture != null) {
                batch.draw(closeButtonTexture, quitButton.x, quitButton.y, quitButton.width, quitButton.height);
            }
        } else {
            // Afficher les boutons avec les textures (pendant la course)
            Texture currentButtonTexture = null;
            if (course.estEnCours()) {
                currentButtonTexture = pauseButtonTexture;  // Bouton Pause
            } else if (course.estEnPause()) {
                currentButtonTexture = playButtonTexture;   // Bouton Reprendre (Play)
            } else {
                currentButtonTexture = playButtonTexture;   // Bouton Commencer (Play)
            }
            
            if (currentButtonTexture != null) {
                batch.draw(currentButtonTexture, startButton.x, startButton.y, startButton.width, startButton.height);
            }
            
            // Afficher Recommencer et Terminer UNIQUEMENT si en pause
            if (course.estEnPause()) {
                if (replayButtonTexture != null) {
                    batch.draw(replayButtonTexture, restartButton.x, restartButton.y, restartButton.width, restartButton.height);
                }
                
                if (closeButtonTexture != null) {
                    batch.draw(closeButtonTexture, quitButton.x, quitButton.y, quitButton.width, quitButton.height);
                }
            }
        }
        
        // Afficher le compte à rebours par-dessus tout
        if (countdownActive) {
            Texture countdownTexture = null;
            
            if (currentCountdownNumber == 3) {
                countdownTexture = countdown3Texture;
            } else if (currentCountdownNumber == 2) {
                countdownTexture = countdown2Texture;
            } else if (currentCountdownNumber == 1) {
                countdownTexture = countdown1Texture;
            } else if (currentCountdownNumber == 0) {
                countdownTexture = countdown0Texture;
            }
            
            if (countdownTexture != null) {
                // Afficher le compte à rebours au centre de l'écran
                float countdownW = 300f;
                float countdownH = 300f;
                float countdownX = (screenW - countdownW) / 2f;
                float countdownY = (screenH - countdownH) / 2f;
                batch.draw(countdownTexture, countdownX, countdownY, countdownW, countdownH);
            }
        }
    }

    private void drawText(SpriteBatch batch, String text, float x, float y) {
        GlyphLayout g = new GlyphLayout(font, text);
        font.draw(batch, g, x, y);
    }

    private void drawCenteredText(SpriteBatch batch, String text, Rectangle button) {
        GlyphLayout g = new GlyphLayout(font, text);
        g.setText(font, text);
        float x = button.x + (button.width - g.width) / 2f;
        float y = button.y + (button.height + g.height) / 2f;
        font.draw(batch, g, x, y);
    }

    public void update() {
        // Mettre à jour les positions des boutons AVANT de vérifier les clics
        float screenW = Gdx.graphics.getWidth();
        float screenH = Gdx.graphics.getHeight();
        
        startButton.set(screenW - 140f, 20f, 120f, 48f);
        restartButton.set(screenW - 140f, 80f, 120f, 48f);
        quitButton.set(screenW - 140f, 140f, 120f, 48f);
        
        float mx = Gdx.input.getX();
        float my = screenH - Gdx.input.getY();
        
        // Gestion du mode édition de waypoints
        // Touche W (ou Z en AZERTY) pour activer/désactiver le mode édition
        if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.W) || 
            Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.F1)) {
            waypointEditMode = !waypointEditMode;
            if (waypointEditMode) {
                course.pause();
                System.out.println("=== MODE ÉDITION ACTIVÉ ===");
                System.out.println("Flèches/ZQSD : déplacer la caméra");
                System.out.println("Clic gauche : placer un waypoint");
                System.out.println("Touche E : exporter les waypoints");
                System.out.println("Touche X : effacer tous les waypoints");
                System.out.println("Touche W ou F1 : quitter le mode édition");
            } else {
                System.out.println("=== MODE ÉDITION DÉSACTIVÉ ===");
            }
        }
        
        // Si en mode édition
        if (waypointEditMode) {
            // Déplacement de la caméra avec les flèches ou ZQSD
            float delta = Gdx.graphics.getDeltaTime();
            float cameraMove = CAMERA_SPEED * delta;
            
            if (Gdx.input.isKeyPressed(com.badlogic.gdx.Input.Keys.UP) ||
                Gdx.input.isKeyPressed(com.badlogic.gdx.Input.Keys.Z)) {
                editorCameraY += cameraMove;
            }
            if (Gdx.input.isKeyPressed(com.badlogic.gdx.Input.Keys.DOWN) ||
                Gdx.input.isKeyPressed(com.badlogic.gdx.Input.Keys.S)) {
                editorCameraY -= cameraMove;
            }
            if (Gdx.input.isKeyPressed(com.badlogic.gdx.Input.Keys.LEFT) ||
                Gdx.input.isKeyPressed(com.badlogic.gdx.Input.Keys.Q)) {
                editorCameraX -= cameraMove;
            }
            if (Gdx.input.isKeyPressed(com.badlogic.gdx.Input.Keys.RIGHT) ||
                Gdx.input.isKeyPressed(com.badlogic.gdx.Input.Keys.D)) {
                editorCameraX += cameraMove;
            }
            
            // Limiter la caméra aux limites du circuit
            float circuitMaxX = 3200f * CIRCUIT_ZOOM;
            float circuitMaxY = 1600f * CIRCUIT_ZOOM;
            editorCameraX = Math.max(0f, Math.min(editorCameraX, circuitMaxX));
            editorCameraY = Math.max(0f, Math.min(editorCameraY, circuitMaxY));
            
            // Clic gauche pour placer un waypoint
            if (Gdx.input.justTouched() && Gdx.input.isButtonPressed(com.badlogic.gdx.Input.Buttons.LEFT)) {
                // Convertir les coordonnées écran en coordonnées monde
                float worldX = mx + circuitOffsetX;
                float worldY = my + circuitOffsetY;
                
                // Ajouter le waypoint
                editableWaypoints.add(new float[]{worldX, worldY});
                System.out.println("Waypoint placé : (" + (int)worldX + ", " + (int)worldY + ") - Total: " + editableWaypoints.size());
            }
            
            // Touche E pour exporter les waypoints
            if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.E)) {
                exportWaypoints();
            }
            
            // Touche X pour effacer tous les waypoints
            if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.X)) {
                editableWaypoints.clear();
                System.out.println("Tous les waypoints ont été effacés !");
            }
            
            return; // Ne pas exécuter la logique de jeu en mode édition
        }

        if (Gdx.input.justTouched()) {
            // Si la course est terminée, gérer les boutons Recommencer et Close
            if (raceEnded) {
                if (restartButton.contains(mx, my)) {
                    // Recommencer la course
                    resetRace();
                }
                
                if (quitButton.contains(mx, my)) {
                    Gdx.app.exit();
                }
            } else {
                // Pendant la course, gérer les boutons normaux
                if (startButton.contains(mx, my)) {
                    if (course.estEnCours()) {
                        course.pause();
                    } else if (course.estEnPause()) {
                        course.reprendre();
                    } else {
                        // Démarrer le compte à rebours au lieu de commencer directement
                        startCountdown();
                    }
                }
                
                if (restartButton.contains(mx, my) && course.estEnPause()) {
                    // Réinitialiser aux positions de départ
                    resetRace();
                    startCountdown();
                    System.out.println("Course recommencee !");
                }
                
                if (quitButton.contains(mx, my) && course.estEnPause()) {
                    course.pause();
                    Gdx.app.exit();
                }
            }
        }
        
        // Gestion du compte à rebours
        if (countdownActive) {
            float delta = Gdx.graphics.getDeltaTime();
            countdownTimer += delta;
            
            if (countdownTimer >= COUNTDOWN_DURATION_PER_NUMBER) {
                countdownTimer = 0f;
                currentCountdownNumber--;
                
                if (currentCountdownNumber < 0) {
                    // Compte à rebours terminé, démarrer la course
                    countdownActive = false;
                    course.commencer();
                    if (onStartRace != null) onStartRace.run();
                    System.out.println("Course démarrée après compte à rebours !");
                }
            }
            return; // Ne pas exécuter la logique de jeu pendant le compte à rebours
        }

        if (course.estEnCours() && !raceEnded) {
            float delta = Gdx.graphics.getDeltaTime();
            float circuitMaxX = 3200f * CIRCUIT_ZOOM;
            float circuitMaxY = 1600f * CIRCUIT_ZOOM;
            
            // Contrôles type Snake : chaque flèche = direction fixe avec rotation visuelle
            if (Gdx.input.isKeyPressed(com.badlogic.gdx.Input.Keys.UP) ||
                Gdx.input.isKeyPressed(com.badlogic.gdx.Input.Keys.Z)) {
                playerY += carSpeed * delta;
                playerAngle = 0f;  // Vers le haut
            }
            else if (Gdx.input.isKeyPressed(com.badlogic.gdx.Input.Keys.DOWN) ||
                Gdx.input.isKeyPressed(com.badlogic.gdx.Input.Keys.S)) {
                playerY -= carSpeed * delta;
                playerAngle = 180f;  // Vers le bas
            }
            else if (Gdx.input.isKeyPressed(com.badlogic.gdx.Input.Keys.LEFT) ||
                Gdx.input.isKeyPressed(com.badlogic.gdx.Input.Keys.Q)) {
                playerX -= carSpeed * delta;
                playerAngle = 90f;  // Vers la gauche
            }
            else if (Gdx.input.isKeyPressed(com.badlogic.gdx.Input.Keys.RIGHT) ||
                Gdx.input.isKeyPressed(com.badlogic.gdx.Input.Keys.D)) {
                playerX += carSpeed * delta;
                playerAngle = 270f;  // Vers la droite
            }
            
            playerX = Math.max(0f, Math.min(playerX, circuitMaxX));
            playerY = Math.max(0f, Math.min(playerY, circuitMaxY));
            
            // Détection de collision désactivée pour l'instant
            
            // Gestion de l'IA avec waypoints (mouvement similaire au joueur)
            float oldAiX = aiX;
            float oldAiY = aiY;
            
            float targetX = aiWaypoints[currentWaypoint][0];
            float targetY = aiWaypoints[currentWaypoint][1];
            
            float dx = targetX - aiX;
            float dy = targetY - aiY;
            float distance = (float)Math.sqrt(dx * dx + dy * dy);
            
            // Passer au waypoint suivant si assez proche
            if (distance < 80f) {
                currentWaypoint = (currentWaypoint + 1) % aiWaypoints.length;
                targetX = aiWaypoints[currentWaypoint][0];
                targetY = aiWaypoints[currentWaypoint][1];
                dx = targetX - aiX;
                dy = targetY - aiY;
                distance = (float)Math.sqrt(dx * dx + dy * dy);
            }
            
            if (distance > 0) {
                // Calculer l'angle cible vers le waypoint
                float targetAngle = (float)Math.toDegrees(Math.atan2(dx, dy));
                
                // Normaliser les angles entre 0 et 360
                while (targetAngle < 0) targetAngle += 360f;
                while (targetAngle >= 360f) targetAngle -= 360f;
                while (aiAngle < 0) aiAngle += 360f;
                while (aiAngle >= 360f) aiAngle -= 360f;
                
                // Calculer la différence d'angle la plus courte
                float angleDiff = targetAngle - aiAngle;
                if (angleDiff > 180f) angleDiff -= 360f;
                if (angleDiff < -180f) angleDiff += 360f;
                
                // Rotation progressive de l'IA (comme le joueur)
                float aiTurnSpeed = 120f * settings.getAiSpeedMultiplier(); // Vitesse de rotation de l'IA
                float maxTurn = aiTurnSpeed * delta;
                
                if (Math.abs(angleDiff) > maxTurn) {
                    // Tourner progressivement vers la cible
                    aiAngle += Math.signum(angleDiff) * maxTurn;
                } else {
                    // Si proche de l'angle cible, l'atteindre directement
                    aiAngle = targetAngle;
                }
                
                // Normaliser l'angle de l'IA
                aiAngle = aiAngle % 360f;
                if (aiAngle < 0) aiAngle += 360f;
                
                // Déplacer l'IA dans la direction de son angle (comme le joueur)
                float aiSpeed = carSpeed * settings.getAiSpeedMultiplier() * 0.8f; // Réduire la vitesse de l'IA
                double angleRad = Math.toRadians(aiAngle);
                float newAiX = aiX + (float)(Math.sin(angleRad) * aiSpeed * delta);
                float newAiY = aiY + (float)(Math.cos(angleRad) * aiSpeed * delta);
                
                // Vérifier AVANT de bouger si la nouvelle position est sur la route
                if (isOnRoad(newAiX, newAiY)) {
                    aiX = newAiX;
                    aiY = newAiY;
                } else {
                    // Si la nouvelle position n'est pas sur la route, essayer de corriger
                    // en réduisant le mouvement
                    float reducedAiX = aiX + (float)(Math.sin(angleRad) * aiSpeed * delta * 0.3f);
                    float reducedAiY = aiY + (float)(Math.cos(angleRad) * aiSpeed * delta * 0.3f);
                    
                    if (isOnRoad(reducedAiX, reducedAiY)) {
                        aiX = reducedAiX;
                        aiY = reducedAiY;
                    } else {
                        // Si toujours hors route, passer au waypoint suivant
                        System.out.println("IA hors route à (" + (int)aiX + ", " + (int)aiY + "), waypoint actuel: " + currentWaypoint + " cible: (" + (int)targetX + ", " + (int)targetY + ")");
                        currentWaypoint = (currentWaypoint + 1) % aiWaypoints.length;
                    }
                }
            }
            
            aiX = Math.max(0f, Math.min(aiX, circuitMaxX));
            aiY = Math.max(0f, Math.min(aiY, circuitMaxY));
            
            // Vérifier si le joueur ou l'IA a franchi la ligne d'arrivée
            checkFinishLine();
            
            // Si les deux ont fini, déterminer le gagnant et terminer la course
            if (playerFinished && aiFinished) {
                endRace();
            }
        }
    }
    
    private void checkFinishLine() {
        // D'abord, vérifier si les voitures ont quitté la zone de départ
        if (!playerLeftStart) {
            float distFromStart = (float)Math.sqrt(
                (playerX - FINISH_LINE_X) * (playerX - FINISH_LINE_X) +
                (playerY - FINISH_LINE_Y) * (playerY - FINISH_LINE_Y)
            );
            if (distFromStart > START_ZONE_DISTANCE) {
                playerLeftStart = true;
                System.out.println("JOUEUR a quitté la zone de départ !");
            }
        }
        
        if (!aiLeftStart) {
            float distFromStart = (float)Math.sqrt(
                (aiX - FINISH_LINE_X) * (aiX - FINISH_LINE_X) +
                (aiY - FINISH_LINE_Y) * (aiY - FINISH_LINE_Y)
            );
            if (distFromStart > START_ZONE_DISTANCE) {
                aiLeftStart = true;
                System.out.println("IA a quitté la zone de départ !");
            }
        }
        
        // Vérifier si le joueur franchit la ligne d'arrivée (seulement après avoir quitté le départ)
        if (playerLeftStart && !playerFinished) {
            float distPlayer = (float)Math.sqrt(
                (playerX - FINISH_LINE_X) * (playerX - FINISH_LINE_X) +
                (playerY - FINISH_LINE_Y) * (playerY - FINISH_LINE_Y)
            );
            if (distPlayer < FINISH_LINE_TOLERANCE) {
                playerFinished = true;
                System.out.println("JOUEUR a franchi la ligne d'arrivée !");
                
                // Si le joueur finit en premier, il gagne
                if (!aiFinished) {
                    endRace();
                }
            }
        }
        
        // Vérifier si l'IA franchit la ligne d'arrivée (seulement après avoir quitté le départ)
        if (aiLeftStart && !aiFinished) {
            float distAi = (float)Math.sqrt(
                (aiX - FINISH_LINE_X) * (aiX - FINISH_LINE_X) +
                (aiY - FINISH_LINE_Y) * (aiY - FINISH_LINE_Y)
            );
            if (distAi < FINISH_LINE_TOLERANCE) {
                aiFinished = true;
                System.out.println("IA a franchi la ligne d'arrivée !");
                
                // Si l'IA finit en premier, le joueur perd
                if (!playerFinished) {
                    endRace();
                }
            }
        }
    }
    
    private void endRace() {
        raceEnded = true;
        playerWon = playerFinished && !aiFinished;  // Le joueur gagne s'il a fini et que l'IA n'a pas fini
        course.pause();
        
        // Jouer le son de victoire ou de défaite
        if (playerWon) {
            audioManager.playSound("victory");
            System.out.println("🏆 Son de VICTOIRE joué !");
        } else {
            audioManager.playSound("defeat");
            System.out.println("💔 Son de DÉFAITE joué !");
        }
        
        System.out.println("=== FIN DE LA COURSE ===");
        System.out.println("Résultat: " + (playerWon ? "VICTOIRE !" : "DÉFAITE"));
    }
    
    private void startCountdown() {
        resetRace();
        countdownActive = true;
        currentCountdownNumber = 3;
        countdownTimer = 0f;
        System.out.println("Compte à rebours démarré : 3... 2... 1... GO !");
    }
    
    private void resetRace() {
        playerX = 330f;
        playerY = 300f;
        aiX = 230f;
        aiY = 300f;
        playerAngle = 0f;
        aiAngle = 0f;
        currentWaypoint = 0;
        playerLeftStart = false;  // Réinitialiser l'état de départ
        aiLeftStart = false;
        playerFinished = false;
        aiFinished = false;
        raceEnded = false;
        playerWon = false;
        countdownActive = false;  // Réinitialiser l'état du compte à rebours
        countdownTimer = 0f;
        currentCountdownNumber = 3;
        System.out.println("Course réinitialisée !");
    }

    public boolean isRaceStarted() {
        return course.estEnCours();
    }
    
    private void exportWaypoints() {
        if (editableWaypoints.isEmpty()) {
            System.out.println("Aucun waypoint à exporter !");
            return;
        }
        
        System.out.println("\n=== WAYPOINTS EXPORTÉS ===");
        System.out.println("private float[][] aiWaypoints = {");
        for (int i = 0; i < editableWaypoints.size(); i++) {
            float[] wp = editableWaypoints.get(i);
            System.out.print("    {" + wp[0] + "f, " + wp[1] + "f}");
            if (i < editableWaypoints.size() - 1) {
                System.out.println(",");
            } else {
                System.out.println();
            }
        }
        System.out.println("};");
        System.out.println("Total de waypoints : " + editableWaypoints.size());
        System.out.println("========================\n");
    }

    public void dispose() {
        font.dispose();
        shapeRenderer.dispose();
        if (circuitPixmap != null) {
            circuitPixmap.dispose();
        }
        // Note: Les textures sont gérées par AssetManager, pas besoin de les disposer ici
    }
}
