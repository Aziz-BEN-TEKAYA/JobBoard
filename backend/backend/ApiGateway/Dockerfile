# Image de base : JRE Java 17 (Eclipse Temurin)
FROM eclipse-temurin:17-jre
# Port d'exécution du microservice
EXPOSE 8888
# Copie du jar généré par "mvn clean install" dans l'image
ADD target/ApiGateway-0.0.1-SNAPSHOT.jar app.jar
# Commande exécutée au démarrage du conteneur
ENTRYPOINT ["java", "-jar", "/app.jar"]
