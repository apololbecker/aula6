# 📋 Sistema de Cadastro de Contatos

API REST para gerenciamento de contatos pessoais, desenvolvida com **Spring Boot** e **Spring Data JPA**.

---

## 🚀 Tecnologias utilizadas

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- Spring Validation
- Banco de dados H2 (em memória)
- Swagger / OpenAPI 3 (springdoc)

---

## 📁 Estrutura do projeto

```
src/main/java/com/exemplo/contatosapi/
├── ContatosApiApplication.java   # Classe principal
├── config/
│   └── SwaggerConfig.java        # Configuração do Swagger
├── controller/
│   └── ContatoController.java    # Endpoints REST
├── exception/
│   ├── ContatoNaoEncontradoException.java
│   └── GlobalExceptionHandler.java
├── model/
│   └── Contato.java              # Entidade JPA
├── repository/
│   └── ContatoRepository.java    # Queries JPA
└── service/
    └── ContatoService.java       # Regras de negócio
```

---

## ⚙️ Como executar

### Pré-requisitos
- Java 17+
- IntelliJ IDEA (ou outra IDE)
- Maven (já incluído via `pom.xml`)

### Passos
1. Clone o repositório:
   ```bash
   git clone <url-do-repositorio>
   ```
2. Abra a pasta no IntelliJ: **File > Open** → selecione a pasta do projeto
3. Aguarde o Maven baixar as dependências
4. Execute a classe `ContatosApiApplication`

---

## 🌐 Endpoints disponíveis

Base URL: `http://localhost:8080/api/contatos`

| Método | Endpoint                        | Descrição              |
|--------|---------------------------------|------------------------|
| GET    | `/api/contatos`                 | Listar todos           |
| GET    | `/api/contatos/{id}`            | Buscar por ID          |
| GET    | `/api/contatos/pesquisa?nome=`  | Pesquisar por nome     |
| POST   | `/api/contatos`                 | Criar novo contato     |
| PUT    | `/api/contatos/{id}`            | Atualizar contato      |
| DELETE | `/api/contatos/{id}`            | Deletar contato        |

### Exemplo de body para POST/PUT:
```json
{
  "nome": "João Rocha",
  "email": "joao@email.com",
  "telefone": "(45) 99999-1234"
}
```

---

## 📖 Documentação (Swagger)

Após iniciar a aplicação, acesse:

```
http://localhost:8080/swagger-ui.html
```

---

## 🗄️ Console do banco H2

Para visualizar os dados diretamente no banco:

```
http://localhost:8080/h2-console
```

| Campo    | Valor                  |
|----------|------------------------|
| JDBC URL | `jdbc:h2:mem:contatosdb` |
| Usuário  | `sa`                   |
| Senha    | *(deixar em branco)*   |
