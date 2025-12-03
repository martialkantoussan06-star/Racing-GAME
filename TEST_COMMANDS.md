# 🧪 Racing Game - Test Commands Guide

## Lancer les tests

### 1️⃣ Tests unitaires UNIQUEMENT
```bash
./gradlew :core:test --no-daemon
```
**Exécute:** VehiculeTest, VoitureTest, CircuitTest, CourseTest

**Résultat:**
```
======================================================================
TEST RESULTS
======================================================================
Total tests executed: 77
======================================================================
✅ ALL 77 TESTS PASSED! ✅
======================================================================
```

---

### 2️⃣ Tests unitaires + Séquence + Intégration
```bash
./gradlew :core:test --no-daemon
```

**Exécute:**
- ✅ Unit Tests (VehiculeTest, VoitureTest, CircuitTest, CourseTest)
- ✅ Integration Tests (RaceIntegrationTest)
- ✅ Sequence Tests (GameplaySequenceTest)

**Total:** 77 tests

---

### 3️⃣ Tests + Coverage JaCoCo
```bash
./gradlew :core:test :core:jacocoTestReport --no-daemon
```

**Génère:**
- ✅ Résultats des tests
- ✅ Rapport de couverture HTML
- 📊 Rapports détaillés en XML

**Localisation des rapports:**
- Test Results: `core/build/reports/tests/test/index.html`
- Code Coverage: `core/build/reports/jacoco/test/html/index.html`

---

### 4️⃣ Tests + Coverage + Automatisation (RECOMMANDÉ) ⭐
```bash
./scripts/run_all_tests.sh
```

**Exécute:**
- 🧹 Nettoyage du cache
- 🧪 Tous les 77 tests
- 📊 Génération des rapports JaCoCo
- 📋 Résumé formaté avec emojis
- 🔗 Chemins d'accès aux rapports

**Affichage:**
```
╔════════════════════════════════════════════════════════════════════╗
║           RACING GAME - COMPLETE TEST SUITE RUNNER                ║
╚════════════════════════════════════════════════════════════════════╝

📁 Project Root: /path/to/sprint4_java_game
🧹 Cleaning test cache...
🧪 Running all tests...

======================================================================
TEST RESULTS
======================================================================
Total tests executed: 77
======================================================================
✅ ALL 77 TESTS PASSED! ✅
======================================================================

╔════════════════════════════════════════════════════════════════════╗
║                    ✅ ALL TESTS PASSED! ✅                          ║
╚════════════════════════════════════════════════════════════════════╝

📊 Report Locations:
   • Test Results: /path/to/sprint4_java_game/core/build/reports/tests/test/index.html
   • Code Coverage: /path/to/sprint4_java_game/core/build/reports/jacoco/test/html/index.html

✨ Summary:
   • Unit Tests (VehiculeTest, VoitureTest, CircuitTest, CourseTest)
   • Integration Tests (RaceIntegrationTest)
   • Sequence Tests (GameplaySequenceTest)
```

---

## 🎯 Commande unique à retenir

Pour tout en une seule commande:
```bash
./scripts/run_all_tests.sh
```

**C'est celui-ci que vous devez utiliser!** 🚀

---

## 📊 Fichiers et rapports générés

Après exécution des tests, vous aurez:

```
core/build/
├── reports/
│   ├── tests/test/
│   │   ├── index.html                    ← Test Results (ouvrir dans navigateur)
│   │   ├── classes/
│   │   ├── packages/
│   │   └── ...
│   └── jacoco/test/html/
│       ├── index.html                    ← Code Coverage (ouvrir dans navigateur)
│       ├── com.racinggame.models/
│       ├── com.racinggame.exceptions/
│       └── ...
└── test-results/test/
    ├── TEST-com.racinggame.unitaires.CircuitTest.xml
    ├── TEST-com.racinggame.unitaires.VehiculeTest.xml
    ├── TEST-com.racinggame.unitaires.VoitureTest.xml
    ├── TEST-com.racinggame.unitaires.CourseTest.xml
    ├── TEST-com.racinggame.integration.RaceIntegrationTest.xml
    ├── TEST-com.racinggame.sequence.GameplaySequenceTest.xml
    └── binary/
```

---

## 📈 Résumé des tests

### Total: 77 tests

#### Unit Tests (14 tests)
- **VehiculeTest** (14 tests) - Tests du modèle Vehicule avec validations
- **VoitureTest** (5 tests) - Tests du modèle Voiture (voiture de course)
- **CircuitTest** (26+ tests) - Tests du modèle Circuit
- **CourseTest** (7 tests) - Tests du modèle Course

#### Integration Tests (3 tests)
- **RaceIntegrationTest** (3 tests) - Scénarios d'intégration complets

#### Sequence Tests (12+ tests)
- **GameplaySequenceTest** (12+ tests) - Progression du gameplay et des courses

---

## ✅ Succès attendu

Tous les tests doivent passer avec le message:
```
✅ ALL 77 TESTS PASSED! ✅
```

Si vous avez des tests échoués, consultez les rapports HTML ou les fichiers XML pour les détails.

---

## 🔧 Autres commandes utiles

### Afficher les rapports disponibles
```bash
./gradlew :core:showTestReports --no-daemon
```

### Lancer les tests avec toute la tâche complète
```bash
./gradlew :core:runAllTests --no-daemon
```

### Nettoyer les rapports de tests
```bash
rm -rf core/build/reports/tests core/build/reports/jacoco core/build/test-results
```

### Nettoyer et lancer les tests
```bash
rm -rf core/build/reports/tests core/build/reports/jacoco core/build/test-results && ./scripts/run_all_tests.sh
```

---

## 📝 Notes importantes

1. **Toujours affichage des résultats** - Les tests affichent toujours les résultats même s'ils sont "up-to-date"
2. **Cache automatique nettoyé** - Le script `run_all_tests.sh` nettoie automatiquement le cache
3. **Rapports HTML** - Ouvrez les fichiers `index.html` dans votre navigateur pour voir les détails
4. **JaCoCo Coverage** - La couverture de code est calculée automatiquement avec JaCoCo
5. **Lombok** - Les modèles utilisent Lombok pour la génération des getters/setters

---

**Version:** 1.0  
**Date:** 23 novembre 2025  
**Status:** ✅ All tests passing
