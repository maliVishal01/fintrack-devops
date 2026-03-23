FROM eclipse-temurin:17-jdk-jammy

WORKDIR /app

COPY target/*.jar app.jar

ENTRYPOINT ["java","-Xms256m","-Xmx512m","-jar","app.jar"]
