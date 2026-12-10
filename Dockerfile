FROM eclipse-temurin:25-jdk-alpine AS build
WORKDIR /app
COPY mvnw pom.xml ./
COPY .mvn .mvn
COPY src src
RUN chmod +x mvnw
RUN ./mvnw package -DskipTests

FROM eclipse-temurin:25-jre-alpine AS runtime
COPY --from=build /app/target/*.jar /opt/app/app.jar
RUN addgroup -S appgroup && adduser -S appuser -G appgroup
RUN chown -R appuser:appgroup /opt/app
USER appuser
CMD ["java", "-XX:MaxRAMPercentage=75.0", "-jar", "/opt/app/app.jar"]
