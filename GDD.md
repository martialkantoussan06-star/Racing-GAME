#  Game Design Document (GDD)
# Racing Game

---

##  Document Information

- **Titre du jeu** : Racing Game
- **Version du GDD** : 1.0
- **Date** : 23 Novembre 2025
- **Auteur** : Équipe T-JAV-501-LIL_18
- **Statut** : En développement

---

## 📖 Table des Matières

1. [Vue d'ensemble](#vue-densemble)
2. [Concept du jeu](#concept-du-jeu)
3. [Gameplay](#gameplay)
4. [Mécaniques de jeu](#mécaniques-de-jeu)
5. [Interface utilisateur](#interface-utilisateur)
6. [Graphismes et Audio](#graphismes-et-audio)
7. [Intelligence Artificielle](#intelligence-artificielle)
8. [Niveaux de difficulté](#niveaux-de-difficulté)
9. [Progression](#progression)
10. [Fonctionnalités techniques](#fonctionnalités-techniques)
11. [Architecture technique](#architecture-technique)
12. [Roadmap](#roadmap)

---

##  Vue d'ensemble

### Description courte
Racing Game est un jeu de course en 2D avec vue du dessus où le joueur affronte une intelligence artificielle sur des circuits variés. Le jeu met l'accent sur des contrôles précis, une physique de conduite réaliste et une progression par niveaux de difficulté.

### Genre
- Course automobile 2D
- Vue du dessus (Top-Down)
- Single-player avec IA

### Public cible
- Âge : 7+
- Joueurs occasionnels et hardcore
- Fans de jeux de course rétro

### Plateformes
- PC (Windows, Linux, macOS via LWJGL3)
- Potentiellement : Web (HTML5), Mobile (Android/iOS)

### Moteur
- **LibGDX 1.12.1** - Framework de jeu 2D/3D multi-plateforme
- **Java 21** - Langage de programmation

---

##  Concept du jeu

### Pitch
"Affrontez une IA compétitive sur des circuits techniques dans ce jeu de course 2D au gameplay accessible mais exigeant. Maîtrisez l'art du virage parfait et battez vos adversaires pour devenir le champion !"

### Points forts (USP)
1. **Physique de rotation progressive** - Conduite réaliste avec inertie
2. **IA intelligente** - Adversaire qui suit un chemin optimisé avec 3 niveaux de difficulté
3. **Système de tours complet** - Détection de ligne d'arrivée et gestion des tours
4. **Éditeur de waypoints intégré** - Outil de développement accessible
5. **Interface responsive** - S'adapte à toutes les tailles d'écran

### Inspirations
- Micro Machines (gameplay)
- Super Sprint (vue du dessus)
- Mario Kart (accessibilité)

---

##  Gameplay

### Objectif principal
**Terminer le circuit en premier** en franchissant la ligne d'arrivée avant l'adversaire IA.

### Déroulement d'une partie

1. **Menu principal**
   - Sélection du mode de jeu
   - Accès aux paramètres
   - Quitter

2. **Sélection du circuit**
   - Visualisation du circuit
   - Difficulté estimée
   - Record personnel

3. **Sélection du véhicule**
   - Choix entre plusieurs voitures
   - Aperçu visuel
   - Statistiques (vitesse, maniabilité)

4. **Préparation de la course**
   - Positionnement sur la grille de départ
   - Compte à rebours : 3... 2... 1... GO!

5. **Course**
   - Pilotage du véhicule
   - Éviter les sorties de piste
   - Dépasser l'adversaire
   - Compléter les tours requis

6. **Fin de course**
   - Écran de victoire/défaite
   - Temps de course
   - Possibilité de rejouer ou retourner au menu

### Durée d'une partie
- **1 tour** : 30-60 secondes
- **Course complète** : 1-3 minutes
- **Session de jeu** : 5-30 minutes

---

##  Mécaniques de jeu

### Contrôles du joueur

#### Clavier (AZERTY & QWERTY supportés)

| Action | Touches QWERTY | Touches AZERTY |
|--------|----------------|----------------|
| Accélérer | ↑ | ↑ ou Z |
| Freiner/Reculer | ↓ | ↓ ou S |
| Tourner à gauche | ← | ← ou Q |
| Tourner à droite | → | → ou D |
| Mode édition | W | W ou F1 |

#### Physique de conduite

**Accélération :**
- Vitesse de base : 300 pixels/seconde
- Accélération progressive avec maintien de la touche
- Vitesse maximale atteinte instantanément (arcade)

**Rotation :**
- Vitesse de rotation : 180°/seconde
- Rotation uniquement en mouvement
- Sens de rotation inversé en marche arrière
- Angle stocké de 0° à 360°

**Freinage :**
- Vitesse de freinage : 50% de la vitesse d'accélération
- Possibilité de reculer
- Pas de dérapage (choix gameplay)

**Collisions avec le circuit :**
- Détection pixel-perfect basée sur la couleur
- Blocage immédiat en sortie de piste
- Système de correction automatique si bloqué >30 frames
- Tentatives de repositionnement : +5px dans 4 directions

### Système de tours

#### Détection de la ligne d'arrivée
- **Position** : X=280, Y=300 (coordonnées monde)
- **Tolérance** : 100 pixels de rayon
- **Zone de départ** : 300 pixels autour de la ligne

#### Validation d'un tour
1. Le véhicule doit quitter la zone de départ (>300px)
2. Le véhicule doit revenir dans la zone d'arrivée (<100px)
3. Tour comptabilisé uniquement si ces 2 conditions sont remplies

#### Fin de course
- Détection du premier franchissement de ligne
- Pause automatique du jeu
- Affichage du résultat (Victoire/Défaite)
- Sons de victoire/défaite

### Système de compte à rebours
- Déclenchement : Clic sur "Commencer"
- Durée : 3 secondes (3... 2... 1... GO!)
- Affichage : Textures numériques (0.png, 1.png, 2.png, 3.png)
- Véhicules bloqués pendant le compte à rebours
- Démarrage automatique après "GO!"

---

##  Interface utilisateur

### Menu principal

**Éléments :**
- Titre du jeu (Header.png)
- Bouton "Jouer" (Start_BTN.png)
- Bouton "Paramètres"
- Bouton "Quitter"

**Design :**
- Style minimaliste
- Boutons centrés verticalement
- Hover effect (changement de couleur)
- Espacement : 20px entre les boutons

### Écran de course (HUD)

**Éléments affichés :**
- Position des véhicules (joueur et IA)
- Circuit avec caméra suivant le joueur
- Boutons de contrôle :
  - Commencer/Pause (coin inférieur droit)
  - Recommencer
  - Terminer

**Position de la caméra :**
- Suit le joueur avec offset fixe
- Joueur positionné à 1/4 de la hauteur d'écran
- Caméra centrée horizontalement sur le joueur
- Bordures du circuit comme limites

**Mode édition de waypoints :**
- Activation : Touche W ou F1
- Affichage : 
  - Waypoints : cercles rouges (8px) avec centre jaune (4px)
  - Lignes de connexion : vertes, semi-transparentes (3px)
  - Compteur de waypoints
- Contrôles affichés à l'écran

### Écran de paramètres

**Options disponibles :**
1. **Difficulté de l'IA**
   - Facile (IA à 50%)
   - Moyen (IA à 70%)
   - Difficile (IA à 90%)

2. **Volume de la musique**
   - Slider 0-100%
   - Icône haut-parleur

3. **Volume des effets sonores**
   - Slider 0-100%
   - Icône son

4. **Luminosité**
   - Slider 0-100%
   - Overlay noir avec alpha variable

**Boutons :**
- Retour (sauvegarde automatique)
- Réinitialiser (valeurs par défaut)

### Écran de résultat

**Victoire :**
- Texture "Win.png"
- Bouton "Rejouer" (Replay_BTN.png)
- Bouton "Fermer" (Close_BTN.png)
- Son de victoire

**Défaite :**
- Texture "Lose.png"
- Bouton "Rejouer"
- Bouton "Fermer"
- Son de défaite

---

##  Graphismes et Audio

### Style graphique

**Général :**
- Style 2D flat design
- Vue aérienne (top-down)
- Palette de couleurs vives
- Résolution native : 800×600 (responsive)

**Véhicules :**
- Sprites de voitures en PNG
- Taille : 80×120 pixels affichés
- Rotation dynamique
- Voitures disponibles :
  - Car_1_01.png (rouge)
  - Car_3_01.png (bleue)
  - Car_1_02 à 05, Car_3_02 à 05 (variations)

**Circuits :**
- Image PNG du circuit
- Taille native : 3200×1600 pixels
- Zoom : 2× (6400×3200 pixels monde)
- Couleurs de détection :
  - Noir/Gris foncé : Route valide
  - Autres : Hors piste

**Interface :**
- Boutons avec états hover
- Polices système (BitmapFont)
- Couleurs : Vert pour actions, Rouge pour quitter, Jaune pour édition

### Audio

**Musique de fond :**
- Fichier : `music/background.mp3`
- Lecture en boucle
- Volume réglable
- Activée par défaut

**Effets sonores :**
- **Victoire** : `sounds/victory.mp3`
- **Défaite** : `sounds/defeat.mp3`
- Volume indépendant de la musique

### Assets requis

**Textures :**
- ✅ Voitures : Car_1_01 à 05, Car_3_01 à 05
- ✅ Circuit : circuit1.png, circuit1sanscollision.png
- ✅ UI : Header, boutons (Play, Pause, Replay, Close, Start)
- ✅ Compte à rebours : 0.png, 1.png, 2.png, 3.png
- ✅ Résultats : Win.png, Lose.png
- ✅ Tilesets : TilesetCircuit1, TilesetCircuit2

**Audio :**
- ✅ Musique : background.mp3
- ✅ Sons : victory.mp3, defeat.mp3

---

##  Intelligence Artificielle

### Comportement de l'IA

**Système de waypoints :**
- L'IA suit un chemin prédéfini de 29 waypoints
- Waypoints placés manuellement avec l'éditeur intégré
- Couvrent l'intégralité du circuit

**Navigation :**
- Calcul de la direction vers le waypoint cible
- Distance de validation : 50 pixels du waypoint
- Passage automatique au waypoint suivant
- Boucle infinie (retour au waypoint 0)

**Mouvement :**
- Vitesse de base : 70-90% de la vitesse du joueur (selon difficulté)
- Rotation progressive vers la cible
- Vitesse de rotation : 120°/seconde × multiplicateur de difficulté
- Angle calculé avec `atan2(dx, dy)`

**Gestion des collisions :**
- Détection de sortie de piste
- Si hors piste loin du waypoint (>200px) : téléportation au waypoint suivant
- Si hors piste proche (<200px) : retour à la position précédente
- Système de récupération pour éviter le blocage

### Waypoints du circuit actuel

```java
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
```

---

## 🎚️ Niveaux de difficulté

### Facile

**Caractéristiques :**
- Vitesse IA : 50% de la vitesse joueur (150 px/s)
- Rotation IA : 60°/seconde
- Idéal pour : Débutants, apprentissage des circuits

**Expérience joueur :**
- Victoire facile si pas de sortie de piste
- Temps pour explorer le circuit
- Apprentissage des contrôles

### Moyen (Par défaut)

**Caractéristiques :**
- Vitesse IA : 70% de la vitesse joueur (210 px/s)
- Rotation IA : 84°/seconde
- Idéal pour : Joueurs réguliers

**Expérience joueur :**
- Challenge équilibré
- Nécessite de connaître le circuit
- Erreurs tolérées mais coûteuses

### Difficile

**Caractéristiques :**
- Vitesse IA : 90% de la vitesse joueur (270 px/s)
- Rotation IA : 108°/seconde
- Idéal pour : Joueurs expérimentés, speed-runners

**Expérience joueur :**
- Course serrée
- Pas de droit à l'erreur
- Maîtrise parfaite requise
- Satisfaction élevée en cas de victoire

---

## 📈 Progression

### Système actuel
- **Pas de progression permanente** (design choisi)
- Chaque course est indépendante
- Focus sur l'amélioration des compétences
- Réjouabilité infinie

### Améliorations possibles (Roadmap)

**Système de déblocables :**
- Nouveaux circuits débloqués après victoires
- Nouvelles voitures débloquées
- Couleurs/Skins personnalisables

**Système de records :**
- Meilleur temps par circuit
- Classement par difficulté
- Persistance locale (Preferences)

**Système d'achievements :**
- "Première victoire"
- "Victoire sans sortie de piste"
- "Victoire en Difficile"
- "10 victoires consécutives"

---

##  Fonctionnalités techniques

### Fonctionnalités implémentées 

**Core Gameplay :**
- [x] Système de course avec tours
- [x] Détection de ligne d'arrivée
- [x] Compte à rebours avant départ
- [x] Physique de conduite avec rotation progressive
- [x] Collisions avec le circuit
- [x] Caméra suivant le joueur

**Intelligence Artificielle :**
- [x] Système de waypoints
- [x] Navigation par points de passage
- [x] 3 niveaux de difficulté
- [x] Rotation progressive de l'IA
- [x] Récupération en cas de blocage

**Interface & Menus :**
- [x] Menu principal
- [x] Écran de sélection de voiture
- [x] Écran de paramètres
- [x] Écran de résultat (victoire/défaite)
- [x] HUD de course
- [x] Responsive design

**Audio :**
- [x] Musique de fond
- [x] Effets sonores (victoire/défaite)
- [x] Contrôle du volume
- [x] Gestion centralisée (AudioManager)

**Outils de développement :**
- [x] Éditeur de waypoints intégré
- [x] Caméra libre en mode édition
- [x] Export des waypoints
- [x] Visualisation du chemin IA

**Configuration :**
- [x] Paramètres persistants (Preferences)
- [x] Contrôle de luminosité
- [x] Réglages audio
- [x] Sélection de difficulté

### Fonctionnalités en développement 

**Aucune actuellement** - Version stable

### Fonctionnalités planifiées 

**Courts terme :**
- [ ] Sélection de circuits
- [ ] Nouvelles voitures jouables
- [ ] Mode 2 joueurs local
- [ ] Meilleurs temps sauvegardés

**Moyen terme :**
- [ ] Circuits additionnels
- [ ] Mode Time Trial
- [ ] Système de power-ups
- [ ] Effets visuels (particules, trainées)

**Long terme :**
- [ ] Éditeur de circuits
- [ ] Mode carrière
- [ ] Multijoueur en ligne
- [ ] Classements en ligne

---

##  Architecture technique

### Technologies

**Framework & Langage :**
- LibGDX 1.12.1 (Framework de jeu 2D/3D)
- Java 21 (Langage de programmation)
- LWJGL3 (Backend desktop)
- Gradle 8.5 (Build system)

**Librairies utilisées :**
- `com.badlogic.gdx` - Core LibGDX
- `com.badlogic.gdx.graphics` - Rendu 2D
- `com.badlogic.gdx.audio` - Gestion audio
- `com.badlogic.gdx.math` - Mathématiques (vecteurs, matrices)
- `com.badlogic.gdx.utils` - Utilitaires (Preferences, etc.)

### Architecture du code

**Pattern principal : State Machine**
```
Main.java (ApplicationListener)
├── MenuScreen
├── CircuitScreen
├── CarSelectionScreen
├── RaceScreen (État principal)
├── SettingsScreen
└── Transition entre états
```

**Singletons :**
- `AssetManager` - Gestion centralisée des ressources
- `AudioManager` - Gestion de la musique et sons
- `Settings` - Configuration et persistance

**Modèles de données :**
```
com.racinggame.models/
├── Course.java (État de la course)
├── Vehicule.java (Classe abstraite)
├── Voiture.java (Implémentation)
├── Moto.java (Implémentation)
├── Pilote.java (Conducteur)
├── Circuit.java (Données circuit)
└── DetailsCourse.java (Résultats)
```

### Flux de données

**Initialisation :**
```
Lwjgl3Launcher → Main.create() → AssetManager.loadAll() → MenuScreen
```

**Boucle de jeu :**
```
Main.render()
  ↓
RaceScreen.update() (60 FPS)
  ├── Input handling
  ├── Physics update
  ├── AI update
  ├── Collision detection
  └── Game state check
  ↓
RaceScreen.render()
  ├── Draw circuit
  ├── Draw vehicles
  ├── Draw UI
  └── Draw overlays
```

**Système de persistance :**
```
Settings.getInstance()
  ↓
Gdx.app.getPreferences("RacingGameSettings")
  ↓
saveSettings() / loadSettings()
  ↓
Fichier local: ~/.prefs/RacingGameSettings
```


## 📞 Contact & Support

**Repository GitHub :**
- Organization : EpitechMscProPromo2028
- Repository : T-JAV-501-LIL_18
- Branche principale : martial

**Documentation :**
- README.md - Guide d'installation et utilisation
- JAVADOC.md - Documentation du code
- GDD.md - Ce document

---

*Document maintenu à jour au fur et à mesure du développement*
*Dernière mise à jour : 23 Novembre 2025*
