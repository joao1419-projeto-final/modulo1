# 📦 Módulo 1 – API Pessoa (Spring Boot + MySQL + Graylog + Docker)

Projeto referente ao **Módulo 1**: API REST para gerenciamento de Pessoas utilizando:

* Spring Boot 3
* JPA + Hibernate
* MySQL
* Log centralizado com Graylog (UDP GELF)
* Docker + Docker Compose
* Padrão de camadas (Controller / Service / Repository)
* CRUD completo

---

## Funcionalidades

* Criar pessoa
* Listar pessoas ativas
* Buscar pessoa por ID
* Atualizar pessoa
* Desativar pessoa (soft delete via campo `ativo`)
* Logs enviados automaticamente para o Graylog via GELF UDP


## 🛠 Como Rodar o Projeto Usando Apenas Docker

### Subir toda a stack (APP + MySQL + MongoDB + OpenSearch + Graylog)

Na raiz do projeto, execute:

```bash
docker compose up -d --build
Isso vai:

Buildar a aplicação Java

Subir banco MySQL

Subir MongoDB

Subir OpenSearch

Subir Graylog

Iniciar a API

⚠️ Observação: Graylog e OpenSearch podem demorar alguns segundos para ficar totalmente operacionais. Aguarde cerca de 1-2 minutos após subir a stack.

🔍 Testando a API
➤ Listar pessoas ativas
bash
Copiar código
GET http://localhost:8080/pessoas
➤ Criar nova pessoa
bash
Copiar código
POST http://localhost:8080/pessoas
Content-Type: application/json

{
    "nome": "nome exemplo",
    "dtNascimento": "xxxx-xx-xx",
    "ativo": true
}
➤ Buscar por ID
bash
Copiar código
GET http://localhost:8080/pessoas/1
➤ Atualizar
bash
Copiar código
PUT http://localhost:8080/pessoas/1
Content-Type: application/json

{
    "nome": "exemplo",
    "dtNascimento": "1990-01-01",
    "ativo": true
}
➤ Desativar (soft delete)
bash
Copiar código
DELETE http://localhost:8080/pessoas/1
📊 Acessando o Graylog
Abra no navegador:

arduino
Copiar código
http://localhost:9000
Login padrão:

user: admin

senha: admin

A senha já está configurada no docker-compose.yml para garantir login imediato.

Verificando se os logs estão chegando
Vá em Search → Streams → All messages

Faça alguma requisição na API

Os logs devem aparecer automaticamente

📝 Estrutura de Logs (GELF UDP)
A aplicação envia logs para o Graylog usando:

logback-spring.xml

Appender GELF UDP

Variável de ambiente GRAYLOG_HOST=modulo1-graylog

Exemplo de log enviado:

bash
Copiar código
INFO [PessoaService] Pessoa criada com sucesso - id=3
🧹 Derrubando toda a stack
bash
Copiar código
docker compose down
Se quiser apagar bancos e dados persistidos:

bash
Copiar código
docker compose down -v
Isso garante que você comece sempre com dados zerados.

