# \# TPPressing

# 

# Gestion d'un pressing en Java (application console).

# 

# Projet réalisé dans le cadre du TP de Conception et Programmation Objet (EPF, 2ème année), par \*\*Yoann Pannetier\*\* et \*\*Matthieu Ronot\*\* (groupe EA).

# 

# \## Contexte

# 

# Un pressing reçoit des vêtements de clients, applique différents types de prestations selon un tarif, puis rend les vêtements. Ce projet modélise cet établissement en programmation orientée objet et sert aussi d'exercice de suivi de version avec Git et GitHub.

# 

# \## Objectifs

# 

# \- Modéliser un pressing avec des classes (clients, dépôts, prestations, établissement).

# \- Utiliser l'héritage pour représenter plusieurs types de prestations.

# \- Sauvegarder et recharger les données dans des fichiers texte.

# \- Suivre l'évolution du projet avec des commits réguliers sur GitHub.

# 

# \## Fonctionnalités réalisées

# 

# Le programme propose un menu interactif :

# 

# 1\. Déposer des vêtements

# 2\. Récupérer des vêtements

# 3\. Lister les dépôts d'un jour donné

# 4\. Lister les dépôts d'un client entre deux dates

# 5\. Afficher l'établissement

# 

# Autres fonctionnalités :

# 

# \- Trois types de prestations : \*\*Standard\*\*, \*\*Express\*\* et \*\*Intensive\*\*, avec un calcul du prix à partir d'une grille de tarifs.

# \- Gestion des clients (nom, téléphone, e-mail optionnel).

# \- Sauvegarde automatique des clients et des dépôts dans `fichierClients.txt` et `fichierDepots.txt`, rechargés au démarrage.

# 

# \## Technologies utilisées

# 

# \- Java (JDK 8 ou supérieur)

# \- NetBeans (projet Ant)

# \- Git et GitHub

# 

# \## Structure du projet

# 

# ```

# TPPressing/

# ├── src/tppressing/

# │   ├── Client.java

# │   ├── Depot.java

# │   ├── Etablissement.java

# │   ├── Prestation.java

# │   ├── PrestationStandard.java

# │   ├── PrestationExpress.java

# │   ├── PrestationIntensive.java

# │   └── TPPressing.java        (programme principal)

# ├── fichierClients.txt

# ├── fichierDepots.txt

# ├── build.xml, manifest.mf, nbproject/   (configuration NetBeans)

# └── README.md

# ```

# 

# \## Ouvrir et exécuter le projet

# 

# \*\*Avec NetBeans\*\*

# 1\. `File > Open Project` et sélectionner le dossier du dépôt cloné.

# 2\. Lancer le projet avec `Run` (F6).

# 

# \*\*En ligne de commande\*\* (depuis la racine du dépôt, pour que les fichiers `.txt` soient trouvés)

# ```

# javac -d out src/tppressing/\*.java

# java -cp out tppressing.TPPressing

# ```

# 

# \## Historique du projet

# 

# Le développement a été suivi par commits successifs : classes de base, prestations, dépôts, établissement, programme principal, fichiers de données, configuration NetBeans.

