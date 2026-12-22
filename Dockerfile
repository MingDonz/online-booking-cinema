FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /workspace

COPY pom.xml .
COPY eureka-server/pom.xml eureka-server/pom.xml
COPY cinema-service/pom.xml cinema-service/pom.xml
COPY booking-service/pom.xml booking-service/pom.xml
COPY user-service/pom.xml user-service/pom.xml
COPY notification-service/pom.xml notification-service/pom.xml
COPY api-gateway/pom.xml api-gateway/pom.xml

RUN mvn -B -DskipTests dependency:go-offline

COPY eureka-server/src eureka-server/src
COPY cinema-service/src cinema-service/src
COPY booking-service/src booking-service/src
COPY user-service/src user-service/src
COPY notification-service/src notification-service/src
COPY api-gateway/src api-gateway/src

RUN mvn -B -DskipTests package

FROM eclipse-temurin:21-jre
ARG MODULE
WORKDIR /app

RUN apt-get update && apt-get install -y --no-install-recommends curl && rm -rf /var/lib/apt/lists/*
COPY --from=build /workspace/${MODULE}/target/*.jar app.jar

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
