#!/bin/bash

#  Nettoyage et préparation
rm -rf build
rm -f JeuPuzzle.jar
mkdir -p build/view

# On compile tout vers le dossier 'build'
javac -d build -sourcepath src src/*.java src/**/*.java

# Copie des ressources (Indispensable pour le JAR !)
cp src/view/*.jpg build/view/

# Création du jar:  On le fait AVANT de lancer le jeu, comme ça il est prêt quoi qu'il arrive
echo "Main-Class: TestViewGraphique" > manifest.txt
jar cvfm JeuPuzzle.jar manifest.txt -C build .
rm manifest.txt

echo "---------------------------------------"
echo " JAR généré : JeuPuzzle.jar"
echo "---------------------------------------"

# On peut lancer soit le dossier build, soit directement le JAR qu'on vient de créer !
echo "🚀 Lancement du test..."
java -jar JeuPuzzle.jar