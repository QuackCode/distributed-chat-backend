FROM eclipse-temurin:21-jdk AS builder

WORKDIR /distributedchat

COPY . .

RUN chmod +x mvnw
RUN ./mvnw clean package -DskipTests

FROM eclipse-temurin:21-jre

WORKDIR /distributedchat

COPY --from=builder /distributedchat/target/distributed-chat-backend-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]