# Use Java 17
FROM eclipse-temurin:17-jdk

WORKDIR /app

# Instala wget e dockerize
RUN apt-get update && apt-get install -y wget \
    && wget https://github.com/jwilder/dockerize/releases/download/v0.6.1/dockerize-linux-amd64-v0.6.1.tar.gz \
    && tar -C /usr/local/bin -xzvf dockerize-linux-amd64-v0.6.1.tar.gz \
    && rm dockerize-linux-amd64-v0.6.1.tar.gz

# Copia o JAR da aplicação
COPY target/modulo1-0.0.1-SNAPSHOT.jar app.jar

# Espera os serviços e inicia a aplicação
ENTRYPOINT ["dockerize", "-wait", "tcp://mysql:3306", "-wait", "tcp://opensearch:9200", "-timeout", "120s", "java", "-jar", "app.jar"]
