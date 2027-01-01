from gradle:9-jdk-25-and-25-alpine as build
WORKDIR /app
COPY . .
run gradle build --no--daemon

FROM eclipse-temurin:25

WORKDIR /app

COPY --from=build /app/libs/*.jar /app/agendador-tarefas.jar

EXPOSE 8081

CMD ["java", "-jar", "/app/agendador-tarefas.jar"]