#!/bin/bash

# 1. On nettoie et on crée le dossier build
mkdir -p build

# 2. On compile tout proprement
javac -d build -sourcepath src src/*.java src/**/*.java

# 3. LE TRUC QUI MANQUE : On copie les images au bon endroit !
# On crée le dossier view dans build s'il n'existe pas
mkdir -p build/view
# On copie toutes les images de src/view vers build/view
cp src/view/*.jpg build/view/

# 4. On lance le test graphique
java -cp build TestViewGraphique