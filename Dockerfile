# ── Build Stage ───────────────────────────────────────────────────────────────
FROM eclipse-temurin:25-jdk-jammy AS build
WORKDIR /app

# Copy wrapper and build descriptor first so dependency download is cached
# independently of source changes
COPY gradlew .
COPY gradle/ gradle/
COPY build.gradle.kts settings.gradle.kts ./
RUN chmod +x gradlew && ./gradlew dependencies --no-daemon

# Now copy source and produce the executable JAR
COPY src/ src/
RUN ./gradlew bootJar --no-daemon

# ── Runtime Stage ─────────────────────────────────────────────────────────────
FROM eclipse-temurin:25-jre-jammy AS runtime
WORKDIR /app

# Run as non-root for security
RUN groupadd --system appgroup && useradd --system --gid appgroup appuser
USER appuser

COPY --from=build /app/build/libs/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]