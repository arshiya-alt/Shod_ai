# Use OpenJDK runtime
FROM eclipse-temurin:17-jre

# Set working directory
WORKDIR /app

# Copy the packaged JAR 
COPY target/contest-0.0.1.jar app.jar

# Expose Spring Boot default port
EXPOSE 8080

# Run the JAR
ENTRYPOINT ["java","-jar","/app/app.jar"]
