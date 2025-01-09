FROM openjdk:17-jdk-alpine

WORKDIR /app

# Copie du wrapper Maven et du pom.xml
COPY mvnw .
COPY .mvn .mvn
COPY pom.xml .

# Téléchargement des dépendances
RUN ./mvnw dependency:go-offline -B

# Copie du code source
COPY src src

# Exposition du port 8080
EXPOSE 8081

# Commande pour lancer l'application
CMD ["./mvnw", "spring-boot:run"]
