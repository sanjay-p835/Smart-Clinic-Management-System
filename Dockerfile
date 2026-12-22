# Build stage
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /workspace
COPY pom.xml .
COPY src ./src
RUN mvn -B -DskipTests package

# Runtime stage
FROM eclipse-temurin:17-jre
WORKDIR /app
RUN useradd --system --uid 1001 clinicuser
COPY --from=build /workspace/target/smart-clinic-management-1.0.0.jar app.jar
USER clinicuser
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
