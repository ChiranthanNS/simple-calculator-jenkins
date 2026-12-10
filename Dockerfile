# Runtime-only image; Jenkins builds the JAR before this image is created.
FROM eclipse-temurin:17-jre

WORKDIR /app
COPY target/simple-calculator-1.0-SNAPSHOT.jar app.jar

# Run the calculator when a container starts.
ENTRYPOINT ["java", "-jar", "app.jar"]
