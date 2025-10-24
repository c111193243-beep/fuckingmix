# backend/Dockerfile
FROM gradle:8.7-jdk21 AS build
WORKDIR /workspace
COPY . .
# 顯示更多日誌，看問題在哪
RUN gradle --no-daemon --stacktrace --info clean shadowJar

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /workspace/build/libs/*-all.jar /app/app.jar
ENV PORT=8080
EXPOSE 8080
CMD ["sh", "-c", "java -jar /app/app.jar"]
