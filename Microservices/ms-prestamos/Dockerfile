FROM eclipse-temurin:21-jre-alpine
RUN apk add --no-cache curl bash
WORKDIR /app

COPY target/ms-prestamos-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8097
ENTRYPOINT ["java", "-jar", "app.jar"]