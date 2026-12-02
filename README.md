# TP2 — Application en couches : gestion d'étudiants

**Nom :** Yasser Hakim  
**Groupe :** INGTA3-SE-A

## Description

Cette application Spring Boot expose une API REST de gestion d'étudiants, organisée en trois couches : Controller, Service et Repository.
Les dépendances entre les couches sont injectées par le constructeur.
Les étudiants sont gardés en mémoire dans une liste Java et disparaissent à l'arrêt de l'application.

## Lancement

```bash
./mvnw spring-boot:run
```

L'API est alors disponible sur `http://localhost:8080/api/etudiants`.
La documentation Swagger est accessible sur `http://localhost:8080/swagger-ui.html`.

## Architecture en trois couches

```
   Client (Swagger / Postman)
              │  requête HTTP
              ▼
┌───────────────────────────────┐
│  EtudiantController           │  Couche présentation : reçoit les requêtes HTTP,
│  (@RestController)            │  appelle le service et renvoie le bon code HTTP.
└───────────────┬───────────────┘
                ▼
┌───────────────────────────────┐
│  EtudiantService              │  Couche métier : applique les règles
│  (@Service)                   │  (nom et email obligatoires) puis délègue.
└───────────────┬───────────────┘
                ▼
┌───────────────────────────────┐
│  EtudiantRepository           │  Couche d'accès aux données : stocke et
│  (@Repository)                │  retrouve les étudiants dans une liste en mémoire.
└───────────────────────────────┘
```

La classe `AfficheurBeans` (`@Component`, `CommandLineRunner`) affiche au démarrage les beans dont le nom contient « etudiant ».

## Routes

| Opération | Verbe et URL | Corps de la requête | Réponse en cas de succès | Cas d'erreur |
|---|---|---|---|---|
| Lister ou rechercher | `GET /api/etudiants` / `GET /api/etudiants?filiere=Informatique` | aucun | 200 + la liste (filtrée si `filiere` est présent, vide si aucun étudiant) | — |
| Lire un étudiant | `GET /api/etudiants/{id}` | aucun | 200 + l'étudiant | 404 si l'identifiant n'existe pas |
| Créer | `POST /api/etudiants` | JSON de l'étudiant | 201 + l'étudiant créé (identifiant attribué par le serveur) | 400 si le nom ou l'email est vide |
| Supprimer | `DELETE /api/etudiants/{id}` | aucun | 204 sans contenu | 404 si l'identifiant n'existe pas |

Format d'un étudiant : `{ "id": 1, "nom": "Amine", "email": "amine@sesame.tn", "filiere": "Informatique" }`

## Console au démarrage

On y voit les beans `etudiantController`, `etudiantService` et `etudiantRepository` affichés par `AfficheurBeans`.

![Console au démarrage](captures/console.png)

## Tests (Swagger)

**Test 1 — `GET /api/etudiants` → 200 + les 3 étudiants**  
![Test 1](captures/test1.png)

**Test 2 — `GET /api/etudiants?filiere=Informatique` → 200 + les 2 étudiants en Informatique**  
![Test 2](captures/test2.png)

**Test 3 — `GET /api/etudiants?filiere=Droit` → 200 + liste vide**  
![Test 3](captures/test3.png)

**Test 4 — `GET /api/etudiants/1` → 200 + l'étudiant 1**  
![Test 4](captures/test4.png)

**Test 5 — `GET /api/etudiants/99` → 404**  
![Test 5](captures/test5.png)

**Test 6 — `POST /api/etudiants` `{"nom":"Salma","email":"salma@sesame.tn","filiere":"Gestion"}` → 201 + étudiant avec id = 4**  
![Test 6](captures/test6.png)

**Test 7 — `POST /api/etudiants` `{"nom":"","email":"x@sesame.tn","filiere":"Gestion"}` → 400**  
![Test 7](captures/test7.png)

**Test 8 — `DELETE /api/etudiants/4` → 204 (corps vide)**  
![Test 8](captures/test8.png)

## Pourquoi injecter les dépendances par le constructeur ?

- Les dépendances sont déclarées `final` : elles sont obligatoires et ne peuvent plus changer après la création de l'objet.
- Un objet ne peut pas exister sans ses dépendances : il n'est jamais dans un état incomplet.
- Les dépendances sont visibles dans la signature du constructeur, ce qui rend la classe plus lisible.
- La classe est facile à tester : on peut lui passer d'autres implémentations sans démarrer Spring.
- Spring crée et fournit lui-même les objets : aucune classe n'écrit `new EtudiantService()` ou `new EtudiantRepository()`, ce qui réduit le couplage.
