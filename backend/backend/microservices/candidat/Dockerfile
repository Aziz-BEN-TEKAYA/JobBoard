# Image de base : JRE Java 21 (Eclipse Temurin)
FROM eclipse-temurin:21-jre
# Port d'exécution du microservice
EXPOSE 9091
# Copie du jar généré par "mvn clean install" dans l'image
ADD target/candidat-0.0.1-SNAPSHOT.jar app.jar
# Commande exécutée au démarrage du conteneur
ENTRYPOINT ["java", "-jar", "/app.jar"]
