#  Racing Game - Jeu de Course 2D

Un jeu de course en 2D développé avec [libGDX](https://libgdx.com/) dans le cadre du projet T-JAV-501.

![Java](https://img.shields.io/badge/Java-21-orange)
![LibGDX](https://img.shields.io/badge/LibGDX-1.12.1-red)
![Gradle](https://img.shields.io/badge/Gradle-8.5-blue)

##  Description

Jeu de course en 2D avec vue du dessus où vous affrontez une IA sur un circuit personnalisé. Le jeu propose plusieurs niveaux de difficulté, un système de tours, un compte à rebours avant le départ, et des contrôles réactifs avec rotation progressive des véhicules.

##  Fonctionnalités

### 🎮 Gameplay
- **Système de course** : Course en tours avec détection de la ligne d'arrivée
- **Compte à rebours** : 3-2-1 avant le départ de la course
- **Contrôles fluides** : Rotation progressive avec les touches directionnelles
- **Collisions** : Détection de sortie de piste avec système de correction
- **IA compétitive** : Adversaire qui suit un chemin prédéfini avec rotation réaliste

###  Interface
- **Menu principal** : Jouer, Paramètres, Quitter
- **Sélection de voiture** : Choix entre plusieurs véhicules
- **Écran de course** : HUD avec informations de course
- **Résultats** : Écran de victoire/défaite avec animations

###  Paramètres
- **3 niveaux de difficulté** :
  - **Facile** : IA à 50% de vitesse (150 px/s)
  - **Moyen** : IA à 70% de vitesse (210 px/s)
  - **Difficile** : IA à 90% de vitesse (270 px/s)
- **Contrôles audio** : Volume de la musique et des effets sonores
- **Luminosité** : Réglage de la luminosité de l'écran
- **Responsive** : Interface qui s'adapte au redimensionnement de la fenêtre

###  Outils de développement
- **Éditeur de waypoints** : 
  - Activation : Touche `W` ou `F1`
  - Placement de points avec la souris
  - Caméra libre (flèches ou ZQSD)
  - Export des waypoints au format Java
  - Visualisation des chemins avec lignes connectées

##  Contrôles

### En course
- **↑ / Z** : Accélérer
- **↓ / S** : Freiner/Reculer
- **← / Q** : Tourner à gauche
- **→ / D** : Tourner à droite

### Éditeur de waypoints
- **W / F1** : Activer/Désactiver le mode édition
- **Flèches / ZQSD** : Déplacer la caméra
- **Clic gauche** : Placer un waypoint
- **E** : Exporter les waypoints
- **X** : Effacer tous les waypoints

##  Installation et Lancement

### Prérequis
- **Java 21** ou supérieur
- **Gradle** (inclus via wrapper)

### Lancer le jeu

```bash
# Linux/Mac
./gradlew :lwjgl3:run

# Windows
gradlew.bat :lwjgl3:run
```

### Compiler le JAR exécutable

```bash
./gradlew :lwjgl3:jar
```

Le fichier JAR sera disponible dans `lwjgl3/build/libs/`

## 📁 Structure du Projet

```
T-JAV-501-LIL_18/
├── core/                          # Code source principal
│   └── src/main/java/com/racinggame/
│       ├── Main.java              # Classe principale
│       ├── MenuScreen.java        # Menu principal
│       ├── CarSelectionScreen.java # Sélection de voiture
│       ├── RaceScreen.java        # Écran de course (logique principale)
│       ├── SettingsScreen.java    # Paramètres
│       ├── Settings.java          # Gestion des paramètres
│       ├── AssetManager.java      # Gestion des ressources
│       ├── AudioManager.java      # Gestion de l'audio
│       └── models/                # Modèles de données
│           ├── Course.java
│           ├── Voiture.java
│           ├── Circuit.java
│           └── ...
├── lwjgl3/                        # Launcher desktop
├── assets/                        # Ressources du jeu
│   ├── circuits/                  # Images des circuits
│   ├── Voitures/                  # Images des voitures
│   ├── sounds/                    # Effets sonores
│   └── music/                     # Musiques de fond
└── build.gradle                   # Configuration Gradle
```

## 🎨 Assets

### Circuits
- `circuit1sanscollision.png` : Circuit principal 

### Voitures
- `Car_1_01.png` : Voiture joueur/IA 1
- `Car_3_01.png` : Voiture joueur/IA 2

### Audio
- **Musique** : Fond sonore en boucle pendant la course
- **Effets** : Sons de victoire/défaite

## 🏗️ Architecture Technique

### Technologies
- **LibGDX 1.12.1** : Framework de jeu 2D/3D
- **Java 21** : Langage de programmation
- **Gradle 8.5** : Système de build

### Systèmes implémentés
1. **Système de rendu** : SpriteBatch pour l'affichage 2D
2. **Système de caméra** : Suivi du joueur avec offset fixe
3. **Système de waypoints** : Navigation de l'IA par points de passage
4. **Système audio** : Gestion centralisée avec contrôle du volume
5. **Système de paramètres** : Persistance avec Preferences
6. **Gestion d'état** : Pattern State pour les différents écrans

## 🐛 Commandes Gradle Utiles

```bash
# Compiler le projet
./gradlew build

# Nettoyer les builds
./gradlew clean

# Lancer les tests
./gradlew test

# Générer le JAR
./gradlew :lwjgl3:jar

# Lancer le jeu
./gradlew :lwjgl3:run
```



## 📝 Notes de Développement

### Système de waypoints de l'IA
L'IA suit un chemin prédéfini de 29 waypoints qui couvrent l'ensemble du circuit. Les waypoints ont été placés manuellement à l'aide de l'éditeur intégré et exportés au format Java.

### Responsivité
Le jeu s'adapte automatiquement au redimensionnement de la fenêtre. Les boutons et l'interface sont repositionnés dynamiquement en fonction de la taille de l'écran.

### Performance
- Vitesse du joueur : 300 pixels/seconde
- FPS cible : 60 FPS
- Résolution du circuit : 3200x1600 pixels (zoom x2)

## 🔧 Dépannage

### Le jeu ne se lance pas
```bash
# Tuer les processus Java en cours
pkill -9 java

# Nettoyer et relancer
./gradlew clean
./gradlew :lwjgl3:run
```


### Erreurs de compilation
```bash
# Forcer le refresh des dépendances
./gradlew --refresh-dependencies build
```


