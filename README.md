# Todo List JEE

Application web Java EE de gestion de tâches personnelles, développée avec Servlets et déployée sur Apache Tomcat.

## Technologies utilisées

- Java 17
- Jakarta Servlet 6.0
- Apache Tomcat 10.1
- Maven
- HTML5

## Fonctionnalités

- **Page d'accueil publique** : affiche le nombre total de tâches créées par tous les utilisateurs
- **Connexion utilisateur** : authentification par nom d'utilisateur (sans mot de passe)
- **Espace personnel** : liste des tâches de l'utilisateur connecté avec leur statut
- **Ajout de tâche** : formulaire pour créer une nouvelle tâche
- **Marquer comme terminée** : changer le statut d'une tâche
- **Déconnexion** : destruction de la session utilisateur

## Architecture

```
src/main/java/
├── com.todolist.model/
│   └── Tache.java               # Modèle de données
└── com.todolist.web/
    ├── AccueilServlet.java      # Page publique (@WebServlet /accueil)
    ├── LoginServlet.java        # Connexion (@WebServlet /login)
    ├── EspaceServlet.java       # Espace personnel (@WebServlet /espace)
    ├── AjouterTacheServlet.java # Ajout tâche (@WebServlet /ajouterTache)
    ├── TerminerServlet.java     # Marquer terminée (@WebServlet /terminer)
    └── LogoutServlet.java       # Déconnexion (@WebServlet /logout)

src/main/webapp/
└── login.html                   # Formulaire de connexion
```

## Concepts JEE illustrés

| Concept | Utilisation |
|---|---|
| **Scope Application** | Compteur global de tâches partagé entre tous les utilisateurs |
| **Scope Session** | Données de l'utilisateur connecté et sa liste de tâches |
| **Scope Request** | Lecture des paramètres des formulaires |
| **Pattern PRG** | Redirect après chaque POST pour éviter la re-soumission |
| **Servlet doGet** | Affichage des pages |
| **Servlet doPost** | Traitement des formulaires |

## Installation et lancement

### Prérequis
- JDK 17+
- Apache Tomcat 10.1+
- Maven 3+
- Eclipse IDE for Enterprise Java (recommandé)

### Étapes

1. Cloner le projet :
```bash
git clone https://github.com/ouladbouaziz/todo-list-jee.git
```

2. Importer dans Eclipse :
**File → Import → Maven → Existing Maven Projects**

3. Déployer sur Tomcat :
**Clic droit sur le projet → Run As → Run on Server**

4. Accéder à l'application :
```
http://localhost:8080/todo-list/accueil
```

## Utilisation

1. Aller sur la page d'accueil : `/accueil`
2. Cliquer sur **"Se connecter"**
3. Entrer un nom d'utilisateur
4. Ajouter des tâches depuis l'espace personnel
5. Marquer les tâches comme terminées
6. Se déconnecter via le bouton **"Se déconnecter"**

## Auteur

**Yassine Oulad Bouaziz**  
Étudiant en Génie Informatique — ENSI Tanger  
[GitHub](https://github.com/ouladbouaziz) | [LinkedIn](https://linkedin.com/in/yassine-oulad-bouaziz-3319a02bb)
