# 🚀 MaDemo - Guide de Mise en Route et Monitoring

Ce projet est une application **Spring Boot** conteneurisée avec une pile de monitoring complète (**Prometheus + Grafana**).

---

## 🛠️ Prérequis
*   **Java 17** ou supérieur.
*   **Docker Desktop** (indispensable pour le monitoring).
*   **Maven** (ou utiliser le wrapper `./mvnw`).

---

## 1️⃣ Installation & Configuration du Monitoring

Pour que le monitoring fonctionne, les composants suivants ont été installés et configurés :

### A. Configuration de l'Application (Micrometer & Actuator)
Dans le fichier `pom.xml`, les dépendances suivantes ont été ajoutées :
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-actuator</artifactId>
</dependency>
<dependency>
    <groupId>io.micrometer</groupId>
    <artifactId>micrometer-registry-prometheus</artifactId>
</dependency>
```

Dans `application.properties`, le monitoring est exposé :
```properties
management.endpoints.web.exposure.include=health,info,prometheus,metrics
management.metrics.export.prometheus.enabled=true
```

### B. Installation de Prometheus
Le fichier `prometheus.yml` a été créé pour dire à Prometheus d'aspirer les données du conteneur Java toutes les 5 secondes.

### C. Installation de Grafana
Le fichier `grafana-datasource.yml` configure automatiquement la connexion entre Grafana et Prometheus.

---

## 2️⃣ Lancement de l'Infrastructure (Docker)

Pour installer et lancer toute la pile (App + Prometheus + Grafana), utilisez ces commandes :

1.  **Générer le fichier exécutable (JAR) :**
    ```bash
    ./mvnw clean package -DskipTests
    ```

2.  **Lancer tous les services avec Docker Compose :**
    ```bash
    docker-compose up --build -d
    ```

3.  **Vérifier que tout tourne :**
    ```bash
    docker ps
    ```
    *Vous devriez voir 3 conteneurs : `demo-app`, `prometheus-server` et `grafana-dashboard`.*

---

## 3️⃣ Accès aux Services

| Service | URL | Identifiants |
| :--- | :--- | :--- |
| **Application** | [http://localhost:8080/profil.html](http://localhost:8080/profil.html) | `Lesly` / `LeslyCr7` |
| **Prometheus** | [http://localhost:9090/targets](http://localhost:9090/targets) | Accès libre |
| **Grafana** | [http://localhost:3000](http://localhost:3000) | `admin` / `admin` |

---

## 4️⃣ Configuration des Tableaux de Bord (Grafana)

Une fois sur Grafana :
1.  **Importer le Dashboard** : Allez dans `Dashboards` > `New` > `Import`. Tapez l'ID **11378** et cliquez sur **Load**.
2.  **Sélectionner la source** : Choisissez **Prometheus** et cliquez sur **Import**.
3.  **Si "No Data" s'affiche** :
    *   Réglez le temps en haut à droite sur **"Last 5 minutes"**.
    *   Dans les listes déroulantes en haut, sélectionnez :
        *   Job : `spring-boot-app`
        *   Application : `MaDemoApp`
        *   Instance : `app:8080`

---

## 5️⃣ Commandes Utiles (Maintenance)

*   **Voir les logs de l'application :** `docker logs -f demo-app`
*   **Arrêter tout le monitoring :** `docker-compose down`
*   **Réinitialiser la base de données (H2) :** Redémarrer le conteneur `demo-app`.
