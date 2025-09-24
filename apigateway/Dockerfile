# Stage 1: Build stage
FROM maven:3.9.7-amazoncorretto-17 AS build

# Set working directory
WORKDIR /app

# Copy Maven files first (para cache de dependencias)
COPY pom.xml ./
COPY .mvn .mvn

# Copy source code
COPY src src

# Build JAR (sin tests)
RUN mvn clean install -DskipTests

# Stage 2: Runtime stage
FROM amazoncorretto:17

# Set working directory
WORKDIR /apigateway

# Copy the JAR file from the build stage
COPY --from=build /app/target/*.jar apigateway.jar

# Expose port (ajusta al de tu app, aquí puse 1110 como el tuyo)
EXPOSE 1110

# Run the JAR
ENTRYPOINT ["java", "-jar", "apigateway.jar"]
