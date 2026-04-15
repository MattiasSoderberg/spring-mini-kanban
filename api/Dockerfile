FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /usr/local/spring-mini-kanban

COPY pom.xml .
COPY src src

RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jdk-jammy
WORKDIR /app

COPY --from=build /usr/local/spring-mini-kanban/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java","-Dspring.profiles.active=docker","-jar","/app/app.jar"]