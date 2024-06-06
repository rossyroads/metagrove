FROM eclipse-temurin:17.0.10_7-jdk-alpine
ARG JAR_FILE=build/libs/metagrove-0.1.0.jar.jar
COPY ${JAR_FILE} metagrove.jar
ENTRYPOINT ["java","-Dspring.profiles.active=prod","-jar","/metagrove.jar"]
