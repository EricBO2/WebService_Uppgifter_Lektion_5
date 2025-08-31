FROM openjdk:21-jdk-slim

WORKDIR /app

COPY build/libs/WebService_Uppgifter_Lektion_5-0.0.1-SNAPSHOT-plain.jar /app/my-spring-app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar","/app/my-spring-app.jar"]