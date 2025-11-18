# Módulo 1 – API CRUD de Pessoa

EMódulo 1 – API CRUD de Pessoa

Este projeto implementa uma API REST de Pessoa utilizando Spring Boot 3 e MySQL, com suporte a Docker para fácil execução em qualquer ambiente.

A API permite criar, listar, atualizar e deletar pessoas, retornando apenas aquelas que estão ativas, com paginação de 10 itens por página.

🔧 Tecnologias

Java 17

Spring Boot 3

Spring Data JPA

MySQL 8

Docker & Docker Compose

Maven

Logback para logging

# Rodando a aplicação com Docker
# 1. Clonar o projeto
git clone https://github.com/joao1419/modulo-1

cd modulo-1

# 2. Build da aplicação
mvn clean package -DskipTests

# 3. Subir containers
docker-compose up --build


A aplicação ficará disponível em: http://localhost:8080

O Graylog ficará disponível em: http://localhost:9000

Usuário Graylog: admin

Senha Graylog: admin (ou a que você configurou no docker-compose.yml)

# Endpoints

Base URL: http://localhost:8080/pessoas

GET	/pessoas	Lista todas as pessoas ativas (paginação)

GET	/pessoas/{id}	Retorna os detalhes de uma pessoa

POST	/pessoas	Cria uma nova pessoa

PUT	/pessoas/{id}	Atualiza os dados de uma pessoa

DELETE	/pessoas/{id}	Deleta ou desativa uma pessoa

Exemplo de POST /pessoas:
{
  "nome": "",
  "dtNascimento": "1990-05-15",
  "ativo": true
}

# Observações

Apenas pessoas com ativo = true são retornadas nos endpoints de listagem.

A aplicação cria o banco e as tabelas automaticamente via JPA/Hibernate.
 

# Logs
    Logs no console

Durante a execução, todos os logs do Spring Boot aparecerão no console.

2️⃣ Logs no Graylog

Os logs também podem ser visualizados no Graylog (porta 9000):

docker logs modulo1-graylog --tail 200


A aplicação já está configurada para enviar logs GELF para Graylog usando logback-spring.xml.


Certifique-se de que MySQL, MongoDB e OpenSearch estejam funcionando antes de subir o Graylog e a aplicação.

# Para reiniciar tudo, use:


docker-compose down

docker-compose up --build
