# Projet d’interconnexion réseau

## Présentation

Ce projet met en place, avec Docker, une virtualisation d’infrastructure réseau d'in Système Autonome reliant un opérateur, des particuliers et des réseaux d’entreprise. Il sert à illustrer le routage entre plusieurs sous-réseaux et l’accès à des services réseau, sans nécessiter de matériel dédié.

Les routeurs sont des conteneurs Linux configurés avec Quagga et OSPF. Les réseaux locaux, leurs adresses IP et les liaisons entre routeurs sont définis dans les fichiers Compose. La maquette comprend notamment :

- un réseau opérateur avec des routeurs centraux et des routeurs d’accès pour les particuliers et les entreprises ;
- « box » de particuliers, chacune reliée à des machines de test ;
- réseaux d’entreprise, avec des postes et des routeurs privés ;
- une DMZ; 
- hébergeant des services DNS (BIND) et web (Apache) ;
- des bases MySQL pour l’opérateur et l’entreprise ;
- un serveur TeamSpeak pour la téléphonie vocale.
- un VPN pour accéder au réseau des entreprises à distance.

## Prérequis

- Docker avec Docker Compose (commande `docker-compose`) ;
- un environnement autorisant l’exécution de conteneurs privilégiés et la configuration du réseau.

Les routeurs ont besoin de privilèges et de capacités réseau pour effectuer le routage. Cette maquette est destinée à un environnement de test, pas à une utilisation en production.

## Démarrer la maquette

Depuis la racine du projet, lancez :

```sh
docker-compose build --no-cache
docker-compose up -d
```

Le fichier `docker-compose.yml` rassemble les configurations des réseaux opérateur, entreprise, entreprises secondaire, box et VoIP. Le premier démarrage télécharge également les images nécessaires.

Pour vérifier l’état des conteneurs :

```sh
docker-compose ps
```

Pour consulter les journaux d’un service :

```sh
docker-compose logs -f <nom_du_service>
```

Par exemple : `docker-compose logs -f routeur_central`.

## Vérifier le réseau

Le script suivant génère un inventaire des réseaux Docker, de leurs sous-réseaux et des conteneurs qui y sont connectés :

```sh
bash affichage/verification-reseau.sh
```

Le résultat est écrit dans `rapport-architecture.txt`, qui est remplacé à chaque exécution. Le script liste les réseaux Docker présents sur la machine, pas uniquement ceux de ce projet.

Pour tester la connectivité, ouvrez un shell dans un conteneur de test, puis utilisez les outils réseau disponibles :

```sh
docker exec -it box1_machine1 sh
```

Par exemple, la commande `ping <adresse_IP>` permet de vérifier si une machine ou un routeur est joignable depuis ce conteneur.

## Accéder aux bases de données

Les bases MySQL sont accessibles depuis les conteneurs correspondants :

```sh
docker exec -it data_base_operateur mysql -uroot -p
docker exec -it data_base_entreprise mysql -uroot -p
```

Une fois connecté, choisissez la base et examinez ses tables :

```sql
USE db_utilisateurs;
SHOW TABLES;
SELECT * FROM nom_de_la_table;
```

Les ports exposés sur l’hôte sont `3306` pour la base opérateur et `3307` pour la base entreprise. Les données MySQL sont conservées dans `db/db_operateur` et `db/db_entreprise`. Les identifiants sont définis dans les fichiers Compose ; ceux fournis sont réservés à cette maquette et ne doivent pas être réutilisés en production.

## Arrêter la maquette

Depuis la racine du projet :

```sh
docker-compose down
```

Cette commande arrête et supprime les conteneurs et réseaux créés par Compose. Les données stockées dans les dossiers `db/` restent présentes.

## Organisation des fichiers

- `docker-compose.yml` : point d’entrée qui assemble les différents scénarios Compose.
- `composeOperateur.yml`, `composeEntreprise*.yml`, `composeBox*.yml`, `composeVOIP.yml` : services et sous-réseaux de chaque partie de la maquette.
- `routage/` : configurations Quagga et OSPF des routeurs.
- `Initialisation/` et `CodesVPN/` : scripts de configuration réseau, de filtrage et de tunnels GRE.
- `dns/` : configuration du serveur DNS et fichiers de zones.
- `db/` : données persistantes des bases MySQL.
- `affichage/` : script de génération du rapport d’architecture réseau.
