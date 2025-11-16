# ---- Stage 1: Build the JAR ----
FROM maven:3.9.6-eclipse-temurin-17 AS build

# Create app directory
WORKDIR /app

# Copy pom.xml and download dependencies first (cache friendly)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source code
COPY src ./src

# Build jar
RUN mvn clean package -DskipTests

# ---- Stage 2: Run the JAR ----
FROM eclipse-temurin:17-jdk

WORKDIR /app

# Copy the fat JAR from stage 1
COPY --from=build /app/target/*.jar app.jar

# Expose port (if your app uses server)
EXPOSE 8080

# Run the application
CMD ["java", "-jar", "app.jar"]
