FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
# On copie le fichier JAR généré par Maven dans l'image Docker
COPY target/MaDemo-0.0.1-SNAPSHOT.jar app.jar
# Exposition du port 8080
EXPOSE 8080
# Commande de lancement
ENTRYPOINT ["java", "-jar", "app.jar"]
