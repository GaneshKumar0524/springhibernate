
# ===== Stage 1: Build =====
FROM gradle:8.14.2-jdk17 AS build
WORKDIR /home/gradle/project
COPY . .
RUN gradle build -x test

# ===== Stage 2: Runtime =====
FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
COPY --from=build /home/gradle/project/build/libs/*.jar app.jar
ENTRYPOINT ["java","-jar","app.jar"]