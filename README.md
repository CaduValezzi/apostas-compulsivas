# Guardião de Apostas 🎲

## Descrição do Projeto
O **Guardião de Apostas** é uma API desenvolvida em **Spring Boot** para gerenciamento de apostas e apostadores,
incluindo análise de risco e controle de resultados. O projeto segue boas práticas de arquitetura, separação de camadas
e uso de DTOs, enums e migrações de banco de dados.

---

## Tecnologias Utilizadas
- **Java 17**
- **Spring Boot 3**
- **Spring Data JPA**
- **H2** 
- **Flyway**
- **Lombok**
- **Maven**
- **JUnit 5**

---

##  Configuração e Execução

### Passos
1. Clonar o repositório:
   ```bash
   git clone https://github.com/seu-repo/guardiao-apostas.git
   cd guardiao-apostas
   ```

2. Rodar as migrações e iniciar a aplicação:
   ```bash
   mvn spring-boot:run
   ```

3. A API estará disponível em:
   ```
   http://localhost:8080
   ```

---

##  Acessando o Banco de Dados (H2 Console)

O projeto usa por padrão o banco **H2 em memória**. Para inspecionar os dados:

1. Com a aplicação rodando, acesse:
   ```
   http://localhost:8080/h2-console
   ```

2. Preencha os campos de conexão:
    - **JDBC URL:** `jdbc:h2:mem:apostasdb`
    - **User Name:** `sa`
    - **Password:** (deixe em branco)

3. Clique em **Connect**.  
   Agora você pode executar comandos SQL e visualizar as tabelas (`APOSTADOR`, `APOSTA`, etc.).

 Atenção: como o banco é em memória, os dados são perdidos quando a aplicação é encerrada.  
Se quiser persistência local, altere o `application.properties`:

```properties
spring.datasource.url=jdbc:h2:file:./data/apostasdb
spring.jpa.hibernate.ddl-auto=update
```

---

## Endpoints Principais

### Apostadores
- **Criar Apostador**
  ```http
  POST /apostadores
  Content-Type: application/json

  {
    "nome": "João Silva",
    "email": "joao@email.com"
  }
  ```

   Resposta:
  ```json
  {
    "id": 1,
    "nome": "João Silva",
    "email": "joao@email.com"
  }
  ```

- **Listar Apostadores**
  ```http
  GET /apostadores
  ```

   Resposta:
  ```json
  [
    {
      "id": 1,
      "nome": "João Silva",
      "email": "joao@email.com"
    }
  ]
  ```

---

### Apostas
- **Criar Aposta**
  ```http
  POST /apostas
  Content-Type: application/json

  {
    "valor": 100.0,
    "apostadorId": 1
  }
  ```

   Resposta:
  ```json
  {
    "id": 10,
    "valor": 100.0,
    "resultado": "AGUARDANDO",
    "nivelRisco": "BAIXO"
  }
  ```

- **Listar Apostas**
  ```http
  GET /apostas
  ```

   Resposta:
  ```json
  [
    {
      "id": 10,
      "valor": 100.0,
      "resultado": "AGUARDANDO",
      "nivelRisco": "BAIXO"
    }
  ]
  ```

---

## Testes
Rodar os testes automatizados:
```bash
mvn test
```

---

## Autor
Projeto desenvolvido como parte da disciplina de Arquitetura e Desenvolvimento de APIs.
