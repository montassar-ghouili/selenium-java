# selenium-java

Projet de démonstration Selenium + JUnit 5 (Java 17).

## Prérequis
- Java 17 (Temurin/Zulu/etc.)
- Maven 3.8+
- Google Chrome installé (Selenium Manager gère le driver).

## Lancer localement
```bash
mvn -q test
# Ou un test ciblé
mvn -q -Dtest=GoogleTest test
```

## CI GitHub Actions
Un workflow minimal est fourni dans `.github/workflows/selenium.yml`.
