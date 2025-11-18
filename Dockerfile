# =========================
# 1️⃣ Build do JAR com Maven
# =========================
FROM maven:3.9.4-eclipse-temurin-17 AS build

# Diretório de trabalho no container
WORKDIR /app

# Copia arquivos de configuração do Maven
COPY pom.xml .
COPY src ./src

# Faz o build do JAR (ignora testes)
RUN mvn clean package -DskipTests

# =========================
# 2️⃣ Imagem final só com JRE e JAR
# =========================
FROM eclipse-temurin:17-jdk-jammy

WORKDIR /app

# Copia JAR gerado na fase de build
COPY --from=build /app/target/*.jar app.jar

# Expõe porta do Spring Boot
EXPOSE 8080

# Comando para iniciar a aplicação
ENTRYPOINT ["java", "-jar", "app.jar"]
