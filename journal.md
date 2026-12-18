# JOURNAL TP 05

## ÉTAPE 3

Pour git remote -v, je m'attendais à voir qu'en effet mon origin pointe bien vers Github, en https
Pour git branch -vv, je m'attendais à voir la branche de suivie

## ÉTAPE 7

Seul le dépot sur GitHub a bouger, donc un fast-forward tout simplement pour que le dépot local rattrape le retard. Voici la sortie :
 
remote: Enumerating objects: 5, done.
remote: Counting objects: 100% (5/5), done.
remote: Compressing objects: 100% (2/2), done.
remote: Total 3 (delta 0), reused 0 (delta 0), pack-reused 0 (from 0)
Dépaquetage des objets: 100% (3/3), 936 octets | 936.00 KiO/s, fait.
Depuis https://github.com/armandhelac-blip/demo-git-helac
   2ec995e..bec8718  main       -> origin/main
Mise à jour 2ec995e..bec8718
Fast-forward
 README.md | 1 +
 1 file changed, 1 insertion(+)

Qui confirme un fast-forward

## ÉTAPE 8

git fetch mets à jour le souvenir que mon dépot garde de l'état de GitHub, mais il ne touche pas à ma branche locale main, donc il faut un merge ou un pull pour que le main rattrape

## ÉTAPE 11

Voici le message de rejet verbatim :
 ! [rejected]        tp05 -> tp05 (non-fast-forward)
erreur : impossible de pousser des références vers 'https://github.com/armandhelac-blip/rendu-devops.git'
astuce : Les mises à jour ont été rejetées car le sommet de la branche actuelle est derrière
astuce : son homologue distant. Si vous souhaitez intégrer les changements distants,
astuce : utilisez 'git pull' avant de pousser à nouveau.
astuce : Voir la 'Note à propos des avances rapides' dans 'git push --help' pour plus d'information.



## Etape 13 - prediction 
Prediction : je pense que force-with-lease va publier X' et effacer B1

Reponse de Git (verbatim) :
 ! [rejected]        tp05 -> tp05 (stale info)
erreur : impossible de pousser des references vers le depot distant

J'avais predit que ca effacerait B1, mais ca a refuse (stale info).
force-with-lease a vu que le distant avait bouge (B1) depuis ma derniere synchro, donc il protege B1.

## Etape 14 - apres le fetch
Si je relancais force-with-lease maintenant, B1 serait.
Raison : apres le fetch, ma memoire origin/tp05 correspond au distant (B1), donc le bail passe et le force remplace B1 par X'.
Lecon : git fetch renouvelle le bail. Apres un fetch, force-with-lease ne protege plus, il devient aussi dangereux qu'un --force.

## Etape 15 - apres le rebase
Git a saute mon commit X' ("le commit applique precedemment a ete saute").
Ma correction de message n'a pas survecu : X' avait le meme contenu que X, deja dans l'historique via B1.
Lecon : il fallait corriger le message avant le premier push (etape 10).

## Etape 18 - URLs
URL du commit : https://github.com/armandhelac-blip/rendu-devops/commit/f2ae4fb18e1561eb63908e01b6572a0d6b0a15ca
URL de l'issue : https://github.com/armandhelac-blip/rendu-devops/issues/1
