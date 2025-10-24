FROM gradle:8.7-jdk21 AS build
WORKDIR /workspace
COPY . .
# 產生可執行發行版
RUN gradle --no-daemon --stacktrace --info clean installDist

FROM eclipse-temurin:21-jre
WORKDIR /app
# 專案名是 backend，Gradle 會在 build/install/backend 生成 bin/ 與 lib/
COPY --from=build /workspace/build/install/backend /app
ENV PORT=8080
EXPOSE 8080
# 啟動腳本會自動把 lib/* 放進 classpath，直接跑
CMD ["/app/bin/backend"]
