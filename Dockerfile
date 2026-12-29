# Step 1: build the jar file using Maven and Java 21
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -q package -DskipTests

# Step 2: run the jar with only Java 21 (smaller image, no Maven)
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/crm-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8088
ENTRYPOINT ["java", "-jar", "app.jar"]
