# Stage 1: Build the application using Maven 3.9.9 and Amazon Corretto 25
FROM maven:3.9.11-amazoncorretto-25 AS build
WORKDIR /app

# Copy pom.xml first to leverage Docker layer caching for dependencies
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source code and package the application
COPY src ./src
RUN mvn clean package -DskipTests -B

# Stage 2: Create a lightweight runtime image
FROM amazoncorretto:25-alpine
WORKDIR /app

# Copy the built JAR from the build stage
COPY --from=build /app/target/*.jar order-api.jar


EXPOSE 8080
# ECS task definitions get the dev profile unless ENVIRONMENT overrides it.
ENV ENVIRONMENT=dev
# exec makes java PID 1 so it receives SIGTERM when ECS stops the task.
ENTRYPOINT exec java -jar order-api.jar --spring.profiles.active=$ENVIRONMENT
