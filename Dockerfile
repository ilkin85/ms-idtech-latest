# Use official OpenJDK 17 image
FROM eclipse-temurin:17

# Set working directory
WORKDIR /app

# Copy built jar into container
COPY build/libs/ms-idtech-0.0.1-SNAPSHOT.jar app.jar

# Expose port
EXPOSE 8080

# Run the jar
CMD ["java", "-jar", "app.jar"]