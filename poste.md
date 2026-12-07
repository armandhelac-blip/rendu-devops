# TP 01 — Installer et configurer Git

## Étape 2 — Version de Git
- Prédiction : git version 2.5, une récente ?
- Version réelle : git version 2.56.1

## Étape 3 — Nouveau terminal
- git --version fonctionne directement dans un nouveau terminal : git est installé dans /usr/bin, qui est déjà dans le PATH, donc rien à corriger.

## Étape 5 — Fichier de configuration global
- Chemin : /home/ari/.gitconfig

## Étape 8 — Quel niveau l'emporte
- Git utilise moi@autre-domaine.fr, la valeur locale.
- Règle : le niveau le plus proche du dépôt l'emporte, local > global > system.

## Étape 10 — core.autocrlf input
- Avec input, Git convertit les fins de ligne CRLF en LF quand un fichier entre dans le dépôt (au commit), et ne convertit rien quand il écrit les fichiers sur le disque : ils restent en LF.

## Sortie de git config --global --list --show-origin
```
file:/home/ari/.gitconfig	init.defaultbranch=main
file:/home/ari/.gitconfig	credential.https://github.com.helper=
file:/home/ari/.gitconfig	credential.https://github.com.helper=!/usr/bin/gh auth git-credential
file:/home/ari/.gitconfig	credential.https://gist.github.com.helper=
file:/home/ari/.gitconfig	credential.https://gist.github.com.helper=!/usr/bin/gh auth git-credential
file:/home/ari/.gitconfig	user.name=Armand HELAC
file:/home/ari/.gitconfig	user.email=armand.helac@gmail.com
file:/home/ari/.gitconfig	core.editor=nano
file:/home/ari/.gitconfig	core.autocrlf=input
```
