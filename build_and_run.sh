#!/bin/bash

# Chemin vers le répertoire contenant les librairies externes comme Batik
LIB_PATH="lib"  # Assure-toi que le fichier batik-all-1.16.jar est dans ce dossier

# Répertoire de sortie des fichiers compilés
OUTPUT_DIR="bin"

# Commande de compilation
javac -d "$OUTPUT_DIR" -cp "$LIB_PATH/batik-all-1.16.jar" src/Editeur/Editeur.java src/Parseur/Parseur.java src/Equation/*.java src/SVG/*.java src/Font/*.java src/Main.java

# Vérification si la compilation a réussi
if [ $? -eq 0 ]; then
  echo "Compilation réussie !"
  
  # Commande pour lancer l'application
  java -cp "$OUTPUT_DIR:$LIB_PATH/batik-all-1.16.jar" Main
else
  echo "Erreur de compilation."
fi
