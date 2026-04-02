#!/bin/bash

# 1. Nettoyage et préparation
rm -rf build doc
rm -f JeuPuzzle.jar
mkdir -p build/view

# 2. Compilation
echo "🛠️  Compilation en cours..."
javac -d build -sourcepath src src/*.java src/**/*.java

# 3. Copie des ressources
cp src/view/*.jpg build/view/

# 4. Génération de la Javadoc (La nouveauté)
echo "📚 Génération de la Javadoc..."
javadoc -d doc -sourcepath src -subpackages . -quiet

# 5. Création du JAR
echo "Main-Class: TestViewGraphique" > manifest.txt
jar cvfm JeuPuzzle.jar manifest.txt -C build .
rm manifest.txt

echo "---------------------------------------"
echo "✅ JAR généré : JeuPuzzle.jar"
echo "✅ Documentation générée dans /doc"
echo "---------------------------------------"

# 6. Lancement du test
echo "🚀 Lancement du jeu..."
java -jar JeuPuzzle.jar