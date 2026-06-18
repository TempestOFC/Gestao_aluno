# GestaoAlunos2026

API REST desenvolvida em Spring Boot para simular operações de gerenciamento de alunos, utilizando arquitetura em camadas, Injeção de Dependência e tratamento centralizado de exceções.

## Objetivo

Este projeto foi desenvolvido para fins acadêmicos com o objetivo de demonstrar a utilização dos principais recursos do Spring Boot, incluindo:

* API REST
* Arquitetura em camadas
* Injeção de Dependência
* Tratamento personalizado de exceções
* Manipulação de JSON
* Boas práticas de organização de código

## Tecnologias Utilizadas

* Java 17
* Spring Boot
* Spring Web
* Maven
* Spring Boot DevTools

## Estrutura do Projeto

```text
src/main/java/com/example/gestaoalunos2026
│
├── controller
│   ├── AlunoController.java
│   └── TesteExcecoesController.java
│
├── services
│   └── AlunoService.java
│
├── model
│   └── Aluno.java
│
├── exceptions
│   ├── ExceptionResponse.java
│   ├── RequisicaoInvalidaException.java
│   └── AcessoNaoAutorizadoException.java
│
├── handle
│   └── CustomExceptionHandler.java
│
└── GestaoAlunos2026Application.java
```

## Modelo de Dados

A entidade Aluno possui os seguintes atributos:

| Campo           | Tipo   |
| --------------- | ------ |
| id              | Long   |
| nome            | String |
| sobrenome       | String |
| endereco        | String |
| cpf             | String |
| numeroMatricula | String |
| curso           | String |
| periodo         | String |

## Endpoints da API

### Buscar aluno por ID

```http
GET /aluno/{id}
```

### Buscar todos os alunos

```http
GET /aluno
```

### Cadastrar aluno

```http
POST /aluno
```

Exemplo JSON:

```json
{
  "id": 1,
  "nome": "João",
  "sobrenome": "Silva",
  "endereco": "Rua A",
  "cpf": "12345678900",
  "numeroMatricula": "20260001",
  "curso": "Sistemas de Informação",
  "periodo": "5º"
}
```

### Atualizar aluno

```http
PUT /aluno
```

### Remover aluno

```http
DELETE /aluno/{id}
```

## Teste de Exceções

Foram implementadas rotas específicas para demonstrar o tratamento centralizado de exceções.

### Erro Interno

```http
GET /teste/int/{valor}
```

### Requisição Inválida (400)

```http
GET /teste/bad/{valor}
```

### Não Autorizado (401)

```http
GET /teste/nao/{valor}
```

## Tratamento de Exceções

A aplicação utiliza:

* CustomExceptionHandler
* ExceptionResponse
* RequisicaoInvalidaException
* AcessoNaoAutorizadoException

Todas as exceções retornam:

```json
{
  "timestamp": "2026-01-01T10:00:00",
  "message": "Descrição do erro",
  "detail": "Detalhes da exceção"
}
```

## Como Executar

### Pré-requisitos

* Java JDK 17+
* Maven 3.9+
* VS Code ou IntelliJ IDEA

### Executando o projeto

Clone o repositório:

```bash
git clone <url-do-repositorio>
```

Acesse a pasta:

```bash
cd GestaoAlunos2026
```

Compile o projeto:

```bash
mvn clean install
```

Execute a aplicação:

```bash
mvn spring-boot:run
```

A API estará disponível em:

```text
http://localhost:8080
```

## Conceitos Aplicados

* Spring Boot
* REST API
* Controllers
* Services
* Dependency Injection
* Exception Handling
* Serialização de Objetos
* Organização em Camadas
* JSON Request/Response

## Autor

Projeto desenvolvido para atividade acadêmica da disciplina de Desenvolvimento Web com Spring Boot.
