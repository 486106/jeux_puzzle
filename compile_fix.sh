#!/bin/bash

# 1. Créer le dossier build s'il n'existe pas
mkdir -p build

# 2. Compiler (on met les fichiers sources à la suite)
javac -d build src/utils/*.java src/controllers/*.java src/model/*.java src/view/*.java src/Main.java src/TestViewGraphique.java

# 3. Lancer (si la compil a réussi)
if [ $? -eq 0 ]; then
    echo "Compilation réussie ! Lancement..."
    java -cp build TestViewGraphique
else
    echo "Erreur lors de la compilation."
fi