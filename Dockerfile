# ---- Build Stage ----
    FROM maven:3.9.4-eclipse-temurin-17 AS build
    WORKDIR /app
    
    # Copy pom and download dependencies first (layer caching)
    COPY pom.xml .
    RUN mvn dependency:go-offline
    
    # Copy source code and build
    COPY src ./src
    RUN mvn clean package -DskipTests
    
    # ---- Runtime Stage ----
    FROM eclipse-temurin:17-jdk
    WORKDIR /app
    
    # Copy jar from build stage
    COPY --from=build /app/target/demo-0.0.1-SNAPSHOT.jar app.jar
    
    # Expose port
    EXPOSE 8080
    
    # Run the jar
    ENTRYPOINT ["java","-jar","app.jar"]
    