FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY build/classes /app/classes
RUN mkdir -p /app/data
VOLUME ["/app/data"]
ENTRYPOINT ["java", "-cp", "/app/classes", "quiz.Main"]
