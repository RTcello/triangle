# ------------------------------------------------------------------
# TP2 - Image Docker de l'application Maven
# Build multi-stage : Maven compile, le JRE execute
# ------------------------------------------------------------------

# --- Etape 1 : compilation et tests ---
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app

# On copie d'abord le pom pour profiter du cache des dependances
COPY pom.xml .
RUN mvn -B dependency:go-offline

COPY src ./src
RUN mvn -B clean package

# --- Etape 2 : image d'execution minimale ---
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app
COPY --from=build /app/target/triangle.jar /app/triangle.jar

# Execution avec des cotes par defaut
ENTRYPOINT ["java", "-jar", "/app/triangle.jar"]
CMD ["3", "4", "5"]
