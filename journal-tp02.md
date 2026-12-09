# TP 02 — Journal

## Étape 1
- Git affiche : No commits yet
- src/ est affiché comme un dossier, pas App.java, parce que rien dedans n'est encore suivi.

## Étape 2
- 8 entrées dans .git
- HEAD = la branche courante, objects = le contenu

## Étape 3
- Prédiction : untracked/untracked
- Réel : untracked/untracked

## Étape 4
- Prédiction : staged/unmodified
- Réel : staged/unmodified

## Étape 5
- Prédiction : staged/modified
- Réel : staged/modified
- README.md apparaît 2 fois : dans "Changes to be committed" et dans "Changes not staged for commit". L'index a l'ancienne version, mon dossier a la nouvelle.

## Étape 6
- Prédiction : unmodified/modified
- Réel : unmodified/modified
- Il reste la ligne ajoutée à l'étape 5 (pas commitée car pas ajoutée), et pom.xml et src/ qui ne sont pas suivis.

## Étape 7
- Prédiction : unmodified/unmodified
- Réel : unmodified/unmodified
- README.md n'apparaît plus dans git status.

## Étape 9
- 1re colonne = l'index, 2e colonne = le dossier de travail.
- pom.xml : "A "
- README.md : "MM"
- src/App.java : "??"

## Étape 10
- Commande : git restore --staged README.md
- Le fichier sort de l'index mais je garde mes modifs, elles restent dans le dossier de travail.

## Étape 11
- 3 commits, le dernier : 27886cf

## Sortie de git log --oneline
    27886cf Ajoute le pom.xml et App.java
    11a6bc2 Complète le README
    a163c9d Ajoute le README
