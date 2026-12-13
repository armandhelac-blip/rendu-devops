# TP 04 — Journal

## Étape 3
- Prédiction : pas de commit de fusion, parce que main n'a pas bougé depuis la création de feature-a.
- Résultat : Fast-forward, pas de commit de fusion. Pas d'écart.

## Étape 4
- Git n'a pas créé de commit de fusion parce que main n'avait aucun commit en plus. Il a juste avancé main jusqu'au commit de feature-a.

## Étape 6
- Le commit de fusion a 2 parents. git cat-file -p HEAD | grep parent affiche :
parent 91ef40bfe3c623f6c35d5b7543e80d0bd1af6fbf
parent d70f03a9672c20f5d60fb981d180befb527b806d

## Étape 7 — git lg
```
*   13deee4 (HEAD -> main) Merge branch 'feature-b'
|\  
| * d70f03a (feature-b) Ajoute b.txt
* | 91ef40b Ajoute autre.txt
|/  
* b87630e (feature-a) Ajoute la ligne 4
* 00d2c3b Premier commit
```

## Étape 9
- Message d'erreur de Git :
Fusion automatique de fichier.txt
CONFLIT (contenu) : Conflit de fusion dans fichier.txt
La fusion automatique a échoué ; réglez les conflits et validez le résultat.
- Contenu de fichier.txt en conflit :
```
ligne 1
<<<<<<< HEAD
ligne 2 version main
=======
ligne 2 version C
>>>>>>> feature-c
ligne 3
ligne 4
```

## Étape 10
- J'ai gardé une ligne qui combine les deux versions et supprimé les marqueurs.
- Commande qui termine la fusion : git commit (ou git merge --continue).
- Si on oublie git add, Git refuse de committer : il dit qu'il reste des fichiers non fusionnés.

## Étape 12 — learngitbranching niveau 4
- Commandes : git branch bugFix, git checkout bugFix, git commit, git checkout main, git commit, git checkout bugFix, git rebase main
- rebase rejoue les commits de ma branche par-dessus l'autre branche : l'historique reste en ligne droite, sans commit de fusion.
- Le commit rejoué a un prime (C2 devient C2') parce que c'est un nouveau commit : il a un nouveau parent, donc une nouvelle empreinte.
- Il ne faut pas rebaser des commits déjà poussés et récupérés par d'autres, sinon leur historique ne correspond plus.
