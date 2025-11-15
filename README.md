# Módulo 1 – API CRUD de Pessoa

Este projeto implementa uma API REST de Pessoa utilizando Spring Boot 3 e MySQL, com suporte a Docker para fácil execução em qualquer ambiente.

A API permite criar, listar, atualizar e deletar pessoas, retornando apenas aquelas que estão ativas, e com paginação de 10 itens por página.

# 🔧 Tecnologias

Java 17

Spring Boot 3

Spring Data JPA

MySQL 8

Docker & Docker Compose

Maven

Logback para logging

# Rodando a aplicação

    com docker:
        # Clonar o projeto
            git clone https://github.com/joao1419/modulo-1
            cd modulo1

            # Subir containers
            mvn clean package -DskipTests

            docker-compose up --build
                A aplicação ficará disponível em http://localhost:8080.




# End points
Base URL: http://localhost:8080/pessoas

        GET	/pessoas	Lista todas as pessoas ativas (paginação)
        GET	/pessoas/id	Retorna os detalhes de uma pessoa
        POST	/pessoas	Cria uma nova pessoa
        PUT	/pessoas/id	Atualiza os dados de uma pessoa
        DELETE	/pessoas/id	Deleta ou desativa uma pessoa


# Exemplo POST /pessoas
    Exemplo POST /pessoas:

        {
        "nome": "",
        "dtNascimento": "",
        "ativo": true
        }

# Observações
    penas pessoas com ativo = true são retornadas nos endpoints de listagem.

    A aplicação cria o banco e as tabelas automaticamente via JPA/Hibernate.

    Logging configurado para console, pronto para evolução para Graylog ou outro sistema.s