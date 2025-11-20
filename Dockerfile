# ==========================
# Build da aplicação
# ==========================
FROM maven:3.9.2-eclipse-temurin-17 AS build

WORKDIR /app

# Copia o pom e baixa dependências para cache
COPY pom.xml .
RUN mvn dependency:go-offline

# Copia o código-fonte
COPY src ./src

# Build da aplicação (skip tests para acelerar)
RUN mvn clean package -DskipTests

# ==========================
# Imagem final com JDK
# ==========================
FROM eclipse-temurin:17-jdk

WORKDIR /app

# Copia o JAR do estágio de build
COPY --from=build /app/target/*.jar app.jar

# Porta que o container vai expor
EXPOSE 8080

# Variáveis de ambiente (podem ser sobrescritas pelo docker-compose)
ENV APP_PORT=8080
ENV MYSQL_HOST=mysql
ENV MYSQL_PORT=3306
ENV MYSQL_DATABASE=modulo1db
ENV MYSQL_USER=root
ENV MYSQL_PASSWORD=Root@1234Secure
ENV GRAYLOG_HOST=graylog
ENV GRAYLOG_PORT=12201

# Comando para iniciar a aplicação
ENTRYPOINT ["java","-jar","app.jar"]
