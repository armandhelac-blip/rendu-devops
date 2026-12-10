# TP 03 — Journal

## Étape 3
- Le .gitignore empêche juste les fichiers non suivis d'apparaître dans git status et d'être ajoutés avec un git add normal.
- Il n'empêche pas git add -f, et il ne fait rien sur un fichier déjà suivi.

## Étape 4
- Git ne suit que des fichiers, pas des dossiers. Un dossier vide n'existe pas pour lui, donc on met un fichier vide .gitkeep dedans pour qu'il soit versionné.

## Étape 5
- git ls-files --eol script.sh affiche :
i/lf    w/lf    attr/text eol=lf      	script.sh
- i/lf : dans l'index le fichier est en LF. w/lf : dans mon dossier aussi.

## Étape 7
- Prédiction : oui, l'empreinte va changer.
- Avant amend :
493e882 truc
- Après amend :
acd679f Affiche le nombre d'articles
- L'empreinte a changé : amend ne modifie pas le commit, il en crée un nouveau qui remplace l'ancien. Le message fait partie du commit, donc nouveau message = nouvelle empreinte.

## Étape 9
- Après rm, git status montre deleted mais dans Changes not staged. Il faut faire git add sur le fichier pour que la suppression parte dans le commit.

## Étape 10
- git rm supprime le fichier du disque ET met la suppression dans l'index en une seule commande. Avec rm il fallait faire rm puis git add.

## Étape 11
- Option : git rm --cached
- Le fichier reste sur mon disque mais n'est plus suivi, donc il est de nouveau ignoré. Par contre le commit où il a été ajouté reste dans l'historique.

## Étape 12
- git status -s affiche R  src/App.java -> src/Inventaire.java : Git parle bien d'un renommage.

## Étape 13
- Après git add, git diff n'affiche plus rien.
- git diff compare mon dossier de travail avec l'index. git diff --staged compare l'index avec le dernier commit.

## Étape 14
- git restore src/Inventaire.java

## Étape 15
- git restore --staged src/Inventaire.java

## Étape 16
| Je veux annuler… | Commande | Ce que je perds |
| --- | --- | --- |
| une modification non indexée | git restore <fichier> | la modification, définitivement |
| une indexation | git restore --staged <fichier> | rien, la modif reste dans le dossier |
| le message du dernier commit | git commit --amend -m "nouveau message" | l'ancien commit (nouvelle empreinte) |

## Étape 18
- Prédiction : pop va ressortir essai B (celui du dessus), et essai A deviendra stash@{0}.
- Résultat : c'est bien essai B qui est ressorti, et il reste essai A en stash@{0}. Pas d'écart.

## Étape 19
- apply remet les modifs mais garde l'entrée dans la pile. pop remet les modifs et supprime l'entrée.

## Étape 21 — git lg
* 05a0368 (HEAD -> main) Renomme la classe en Inventaire
* bb77734 Renomme App.java en Inventaire.java
* abe829b Arrête de suivre sortie.bin
* 91a2e54 Ajoute sortie.bin
* db9e3fe Supprime les notes
* 9c43bcb Ajoute des notes
* 6269e6c Supprime le brouillon
* b16ed40 Ajoute un brouillon
* acd679f Affiche le nombre d'articles
* 161c1a6 Ajoute la méthode d'ajout d'article
* 96dbc55 Ajoute un compteur d'articles
* 0670760 Ajoute script.sh et le .gitattributes
* 9ff508b Ajoute le dossier logs
* 59f219c Ajoute le .gitignore
* 232149a Ajoute le journal du TP 02
* 27886cf Ajoute le pom.xml et App.java
* 11a6bc2 Complète le README
* a163c9d Ajoute le README
