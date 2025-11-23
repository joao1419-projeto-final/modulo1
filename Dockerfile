# Etapa 1 — Build com Maven
FROM maven:3.9.6-eclipse-temurin-17 AS builder

WORKDIR /app

# Copia apenas os arquivos necessários para baixar dependências
COPY pom.xml .
RUN mvn dependency:go-offline -B

# copia o código
COPY src ./src

# Gera o JAR
RUN mvn -B -DskipTests package

# Etapa 2 — Runtime com JRE 17
FROM eclipse-temurin:17-jre

WORKDIR /app

# Copia o JAR gerado no build
COPY --from=builder /app/target/modulo1-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
