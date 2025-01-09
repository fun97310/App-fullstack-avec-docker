# Application Full Stack Dockerisée

## Description

Cette application est une application **Full Stack** utilisant **Spring Boot** pour le backend et **Next.js** pour le frontend. Elle permet de gérer une liste de produits dans une base de données **PostgreSQL**. L'application permet d'ajouter, consulter et manipuler des produits.

- Le **backend** (Spring Boot) expose une API RESTful pour la gestion des produits.
- Le **frontend** (Next.js) permet d'interagir avec l'utilisateur pour afficher et ajouter des produits.
- Le **backend** et le **frontend** sont tous deux containerisés à l'aide de **Docker**.

## Fonctionnalités

- Affichage des produits existants.
- Ajout de nouveaux produits via un formulaire.
- Interaction avec une base de données PostgreSQL pour stocker les informations sur les produits.

## Prérequis

Avant de lancer l'application, vous devez avoir **Docker** et **Docker Compose** installés sur votre machine.

- [Télécharger Docker](https://www.docker.com/products/docker-desktop)
- [Télécharger Docker Compose](https://docs.docker.com/compose/install/)

## Lancer l'application

1. **Clonez le repository :**

   ```bash
   git clone https://gitlab.com/fun97310/dockerfullstackapp.git
   cd votre-repository

2. **Construisez et lancez les services avec Docker Compose :**

Dans le dossier racine du projet, exécutez la commande suivante pour construire les images Docker et démarrer les services backend, frontend et base de données :

bash
Copier le code
docker-compose up --build

3. **Accédez à l'application :**

Le frontend sera accessible à l'adresse suivante : http://localhost:3000
Le backend sera accessible à l'adresse suivante : http://localhost:8081

Le backend expose une API REST pour gérer les produits, et le frontend vous permet de les afficher et d'ajouter de nouveaux produits via un formulaire.

## Structure du projet

**backend/** : Contient le code source du backend (Spring Boot).
**frontend/** : Contient le code source du frontend (Next.js).
**docker-compose.yml** : Fichier de configuration Docker Compose qui orchestre les services backend, frontend et PostgreSQL.

## Configurations

Base de données PostgreSQL : La base de données est accessible à partir du service postgres dans le Docker Compose. Par **défaut, les identifiants sont** :

Utilisateur : myuser
Mot de passe : mypassword
Nom de la base de données : mydatabase
CORS : La configuration CORS est définie dans le backend pour autoriser les requêtes provenant du frontend (sur le port 3000).

## Développement
Pour développer sur l'application, vous pouvez modifier directement les fichiers source dans les répertoires frontend/ et backend/. Après chaque modification, il vous suffit de redémarrer les services Docker :


docker-compose down
docker-compose up --build

