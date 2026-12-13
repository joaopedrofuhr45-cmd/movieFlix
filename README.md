# MovieFlix

API REST de catálogo de filmes com cadastro de usuários, login com JWT, categorias e serviços de streaming.

> **Projeto de estudo.** Foi feito a partir de um curso de Java e Spring Boot, e depois eu reorganizei o código por módulos, centralizei o tratamento de erros e adicionei testes.

## Stack

Java 17 · Spring Boot 4.1 · Spring Security + JWT · Spring Data JPA · Flyway · PostgreSQL · Maven

## Módulos

```
modules/
  auth/        login e filtro JWT (SecurityConfig, JwtService, JwtAuthFilter)
  user/        cadastro de usuários
  category/    categorias de filmes
  streaming/   plataformas de streaming
  movie/       filmes (busca, cadastro, edição e remoção)
shared/
  exceptions/  tratamento de erros
```

## Como rodar

Pré-requisitos: JDK 17 e um PostgreSQL. Se você tem Docker, suba um banco pronto:

```bash
docker run --name movieflix-db -e POSTGRES_DB=movieflix -e POSTGRES_USER=movieflix -e POSTGRES_PASSWORD=movieflix -p 5432:5432 -d postgres:16
```

Defina as variáveis de ambiente (os valores abaixo funcionam com o banco do comando acima) e rode:

**Linux / macOS / Git Bash**

```bash
export DB_URL=jdbc:postgresql://localhost:5432/movieflix
export DB_USERNAME=movieflix
export DB_PASSWORD=movieflix
./mvnw spring-boot:run
```

**Windows (PowerShell)**

```powershell
$env:DB_URL="jdbc:postgresql://localhost:5432/movieflix"
$env:DB_USERNAME="movieflix"
$env:DB_PASSWORD="movieflix"
.\mvnw spring-boot:run
```

A API sobe em `http://localhost:8080`. As tabelas são criadas pelo Flyway na primeira execução.

## Variáveis de ambiente

| Variável | Para quê | Exemplo |
|---|---|---|
| `DB_URL` | URL JDBC do PostgreSQL | `jdbc:postgresql://localhost:5432/movieflix` |
| `DB_USERNAME` | usuário do banco | `movieflix` |
| `DB_PASSWORD` | senha do banco | `movieflix` |

Todas são **obrigatórias**: sem elas a aplicação n sobe.

## Autenticação

1. Cadastre um usuário em `POST /movieFlix/user/register`.
2. Faça login em `POST /movieFlix/auth/login` e copie o token da resposta.
3. Envie o token nas demais requisições, no header `Authorization: Bearer <token>`. O token vale 24 horas.

Só o cadastro e o login são públicos. Todo o resto exige token.

## Endpoints

| Rota base | Operações |
|---|---|
| `/movieFlix/user` | `POST /register` |
| `/movieFlix/auth` | `POST /login` |
| `/movieFlix/Category` | `GET`, `POST`, `GET /{id}`, `DELETE /{id}` |
| `/movieFlix/Streaming` | `GET`, `POST`, `GET /{id}`, `DELETE /{id}` |
| `/movieFlix/Movie` | `POST /saver`, `GET /{id}`, `PUT /{id}`, `DELETE /{id}`, `GET /Search` |

## Testes

Testes unitários (não precisam de banco):

```bash
./mvnw test -Dtest='*ServiceTest'
```

O `./mvnw test` completo também roda o teste de contexto do Spring, então precisa do PostgreSQL no ar e das variáveis acima definidas.

## Limitações conhecidas

- O segredo do JWT está fixo em `application.yaml` (`movieFlix.security.secret`). Antes de publicar em produção, troque por uma variável de ambiente.
- Ainda n tem front-end nem documentação Swagger.
