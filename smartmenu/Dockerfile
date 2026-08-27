# ==========================================
# Etapa 1 - Build da aplicação
# ==========================================

FROM maven:3.9.11-eclipse-temurin-21 AS build

WORKDIR /app

COPY pom.xml .

RUN mvn dependency:go-offline

COPY src ./src

RUN mvn clean package -DskipTests

# ==========================================
# Etapa 2 - Runtime
# ==========================================

FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=build /app/target/*.jar smartmenu.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "smartmenu.jar"]