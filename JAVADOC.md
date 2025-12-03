#  Documentation Javadoc - Racing Game

## Génération de la Documentation

### Commande pour générer la Javadoc

```bash
./gradlew generateJavadoc
```

La documentation sera générée dans le dossier : **`docs/javadoc/`**

### Ouvrir la documentation

Après génération, ouvrez le fichier suivant dans votre navigateur :

```
docs/javadoc/index.html
```

## Structure de la Documentation

La documentation Javadoc couvre tous les packages et classes du projet :

###  Packages Principaux

#### `com.racinggame`
Classes principales du jeu :
- **Main** - Point d'entrée et gestion des écrans
- **RaceScreen** - Logique de course et gameplay
- **MenuScreen** - Menu principal
- **CarSelectionScreen** - Sélection de véhicule
- **SettingsScreen** - Paramètres du jeu
- **CircuitScreen** - Sélection du circuit
- **AssetManager** - Gestion des ressources
- **AudioManager** - Gestion de l'audio
- **Settings** - Paramètres persistants
- **BrightnessOverlay** - Contrôle de luminosité

#### `com.racinggame.models`
Modèles de données :
- **Course** - Représente une course
- **Vehicule** - Classe abstraite des véhicules
- **Voiture** - Véhicule de type voiture
- **Moto** - Véhicule de type moto
- **Pilote** - Conducteur d'un véhicule
- **Circuit** - Circuit de course
- **DetailsCourse** - Détails d'une course
- **Admin** - Administration

#### `com.racinggame.lwjgl3`
Configuration desktop :
- **Lwjgl3Launcher** - Launcher LWJGL3
- **MyGame** - Configuration du jeu
- **StartupHelper** - Utilitaires de démarrage

## Informations de Configuration

### Options Javadoc

La configuration actuelle inclut :

- **Titre** : "Racing Game - Documentation API"
- **Encodage** : UTF-8
- **Niveau** : PROTECTED (méthodes publiques et protected)
- **Options** : Auteur, version, liens vers JavaDoc Java 21

### Personnalisation

Pour modifier la configuration, éditez le fichier : **`javadoc.gradle`**

```gradle
options {
    title = "Votre Titre"
    memberLevel = JavadocMemberLevel.PUBLIC // ou PRIVATE, PROTECTED, PACKAGE
}
```

## Bonnes Pratiques

### Ajouter des commentaires Javadoc

#### Pour une classe :
```java
/**
 * Représente un écran de course avec toute la logique de gameplay.
 * <p>
 * Cette classe gère :
 * <ul>
 *   <li>Le rendu du circuit et des véhicules</li>
 *   <li>La détection des collisions</li>
 *   <li>Le système de tours et chronomètre</li>
 *   <li>L'intelligence artificielle de l'adversaire</li>
 * </ul>
 *
 * @author MartialAliou
 * @version 1.0
 * @since 2025-11-22
 */
public class RaceScreen {
    // ...
}
```

#### Pour une méthode :
```java
/**
 * Vérifie si un point se trouve sur la route du circuit.
 * <p>
 * Cette méthode utilise la détection pixel-perfect en vérifiant
 * la couleur de plusieurs points autour de la position donnée.
 *
 * @param worldX position X en coordonnées monde
 * @param worldY position Y en coordonnées monde
 * @return {@code true} si le point est sur la route, {@code false} sinon
 * @see #circuitPixmap
 */
private boolean isOnRoad(float worldX, float worldY) {
    // ...
}
```

#### Pour les paramètres et constantes :
```java
/**
 * Vitesse de base du joueur en pixels par seconde.
 * Cette valeur peut être modifiée par le niveau de difficulté.
 */
private float carSpeed = 300f;

/**
 * Zoom appliqué au circuit pour l'affichage.
 * Valeur de 2.0 signifie que le circuit est agrandi 2x.
 */
private static final float CIRCUIT_ZOOM = 2.0f;
```

## Tags Javadoc Utiles

| Tag | Description | Exemple |
|-----|-------------|---------|
| `@author` | Auteur de la classe | `@author Jean Dupont` |
| `@version` | Version | `@version 1.0` |
| `@since` | Depuis quelle version | `@since 2025-11-22` |
| `@param` | Paramètre de méthode | `@param x position X` |
| `@return` | Valeur de retour | `@return la vitesse actuelle` |
| `@throws` | Exception levée | `@throws IOException si erreur` |
| `@see` | Référence | `@see RaceScreen#update()` |
| `@deprecated` | Méthode obsolète | `@deprecated Utilisez newMethod()` |

## Intégration Continue

### GitHub Actions

Pour générer automatiquement la Javadoc lors d'un push :

```yaml
# .github/workflows/javadoc.yml
name: Generate Javadoc

on:
  push:
    branches: [ main, martial ]

jobs:
  javadoc:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v3
      - name: Set up JDK 21
        uses: actions/setup-java@v3
        with:
          java-version: '21'
          distribution: 'temurin'
      - name: Generate Javadoc
        run: ./gradlew generateJavadoc
      - name: Deploy to GitHub Pages
        uses: peaceiris/actions-gh-pages@v3
        with:
          github_token: ${{ secrets.GITHUB_TOKEN }}
          publish_dir: ./docs/javadoc
```

## Dépannage

### Erreurs courantes

**Erreur : "javadoc: error - The code being documented uses packages in the unnamed module"**
- Solution : Ajoutez `addStringOption('Xdoclint:none', '-quiet')` dans les options

**Erreur : "package com.badlogic.gdx does not exist"**
- Solution : Vérifiez que le classpath inclut toutes les dépendances
- Commande : `./gradlew :core:dependencies`

**Erreur : "encoding CP1252 unmappable character"**
- Solution : Ajoutez `encoding = 'UTF-8'` dans les options

### Commandes de débogage

```bash
# Voir les tâches disponibles
./gradlew tasks --group documentation

# Générer avec logs détaillés
./gradlew generateJavadoc --info

# Nettoyer et régénérer
j'ai./gradlew clean generateJavadoc
```

## Ressources

- [Oracle Javadoc Guide](https://docs.oracle.com/en/java/javase/21/javadoc/)
- [Gradle Javadoc Plugin](https://docs.gradle.org/current/dsl/org.gradle.api.tasks.javadoc.Javadoc.html)
- [LibGDX JavaDoc](https://javadoc.lwjgl.org/)

---

**Note** : Pensez à régénérer la Javadoc après chaque modification significative du code pour maintenir la documentation à jour !
