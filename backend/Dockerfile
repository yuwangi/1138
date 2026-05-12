# Build Stage
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app

# 先拷贝配置和 pom.xml
COPY settings.xml .
COPY pom.xml .

# 预下载依赖 (使用阿里云镜像加速)
RUN mvn -s settings.xml dependency:go-offline -B

# 拷贝源码并打包
COPY src ./src
RUN mvn -s settings.xml package -DskipTests

# Run Stage
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8138
ENTRYPOINT ["java", "-jar", "app.jar"]
