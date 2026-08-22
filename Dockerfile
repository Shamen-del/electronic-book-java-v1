# Render has no native Java runtime, so the backend deploys as a Docker image.
# Multi-stage build: compile with Maven, run on a slim JRE.
#
# Uses the system "mvn" bundled in the maven base image directly, rather
# than the project's ./mvnw wrapper -- avoids wrapper-script quirks
# (line-ending/argument-parsing issues) that can surface only inside
# Docker builds.

FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
