# Use Java 17
FROM eclipse-temurin:17-jdk-alpine

# Set working directory
WORKDIR /app

# Copy jar
COPY target/product-service-0.0.1-SNAPSHOT.jar app.jar

# Expose port
EXPOSE 8080

# Run the application with the active profile set to docker
ENTRYPOINT ["java","-jar","/app/app.jar","--spring.profiles.active=docker"]
