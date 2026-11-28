# java-pitest-sample

Projet d'exemple montrant l'utilisation de [PIT](https://pitest.org/) (mutation testing) avec Maven pour vérifier la qualité des tests unitaires.

## Structure

- `Calculator` : classe proposant les opérations `add`, `subtract`, `multiply` et `divide` (une division par zéro lève une `ArithmeticException`).
- `CalculatorTest` : L'ensemble des méthodes de `Calculator` est testé avec JUnit et AssertJ. Le test de la division par zéro n'est pas couvert correctement afin de voir le résultat dans PIT.

## Commandes utiles

- `./mvnw clean` : supprime les fichiers générés
- `./mvnw compile` : compile le projet
- `./mvnw test` : exécute les tests unitaires
- `./mvnw verify` : exécute les tests puis l'analyse PIT, qui échoue si le score de mutation ou la couverture est inférieur à 80 %

Le rapport PIT est généré dans `target/pit-reports/index.html`.

## GitHub

La GitHub Action `compile-verify` se lance à la création d'une pull request et lors des push sur la branche `develop`. Dependabot vérifie chaque jour les mises à jour Maven et GitHub Actions.