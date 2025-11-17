# Task Manager API - Gerenciador de Tarefas com Spring Boot e JWT

## 1. Integrantes do Grupo

*  Camila do Prado Padalino - RM98316
*  Gabriel Teixeira Machado - RM551570
*  Guilherme Brazioli - RM98237

## 2. Objetivo e Funcionamento do Projeto

Este projeto é uma **API RESTful** para gerenciamento de tarefas (Task Manager), desenvolvida utilizando **Java 21** e o framework **Spring Boot 3.2**. O objetivo principal é demonstrar a aplicação de conceitos avançados de arquitetura de software, persistência de dados e segurança, conforme os critérios de avaliação propostos.

O sistema permite que usuários se autentiquem e gerenciem suas próprias tarefas. Ele implementa dois perfis de usuário:
*   **USER**: Pode criar, listar, e marcar como concluídas suas próprias tarefas.
*   **ADMIN**: Possui todas as permissões do USER e, adicionalmente, pode deletar qualquer tarefa do sistema.

### Funcionamento Resumido

1.  **Autenticação (Login/Registro):** O usuário se registra e faz login, recebendo um **Token JWT** (JSON Web Token).
2.  **Requisições Seguras:** Todas as requisições subsequentes para as rotas de tarefas devem incluir o Token JWT no cabeçalho `Authorization: Bearer <token>`.
3.  **Gerenciamento de Tarefas:** O usuário pode interagir com as tarefas (CRUD - Create, Read, Update, Delete) respeitando as regras de autorização.

## 3. Informações Adicionais e Critérios Atendidos

O projeto foi estruturado para atender integralmente aos critérios de avaliação, focando em uma arquitetura limpa e modular:

| Critério de Avaliação | Implementação no Projeto | Porcentagem |
| :--- | :--- | :--- |
| **Criação de Entities, VO, Enums, Controllers, DTO** | Implementado: `User` e `Task` (Entities), `Role` (Enum), `UserRegisterDTO`, `TaskRequestDTO`, `TaskResponseDTO` (DTOs), `AuthController` e `TaskController` (Controllers). | 5% |
| **Padronização de respostas com Response Entity** | Todas as respostas dos Controllers (`AuthController` e `TaskController`) utilizam `ResponseEntity` para padronizar o status HTTP e o corpo da resposta. | 5% |
| **Tratamento global exceções em classe Advice** | Implementado o `GlobalExceptionHandler` (`@ControllerAdvice`) para capturar e tratar exceções como `MethodArgumentNotValidException`, `NoSuchElementException` e `AccessDeniedException`, retornando um `ErrorResponse` padronizado. | 10% |
| **Implementação de segurança para autenticação de usuário** | Utiliza **Spring Security** e `AuthenticationManager` no `AuthService` para validar credenciais e autenticar o usuário. | 10% |
| **Implementação de segurança para controle de autorização de envio de requisições através de perfis de usuário** | Utiliza `@PreAuthorize` no `TaskController` e a lógica de verificação de `Role` (`ADMIN` ou `USER`) no `TaskService` para garantir que apenas usuários autorizados realizem certas ações (ex: deletar tarefa). | 20% |
| **Implementação de política de seção STATELESS, com validação de autenticação através de Token JWT** | O `SecurityConfiguration` define `SessionCreationPolicy.STATELESS`. O `JwtAuthenticationFilter` intercepta e valida o **Token JWT** em cada requisição, garantindo a política stateless. | 20% |
| **Implementação de casos e uso e regras de negócio como serviços** | O `TaskService` e o `AuthService` encapsulam toda a lógica de negócio (ex: "apenas o criador ou ADMIN pode deletar a tarefa"), mantendo os Controllers limpos. | 20% |
| **Organização modular baseada em serviços mínimos, independentes e reutilizáveis** | Arquitetura organizada em pacotes claros: `model`, `repository`, `service`, `controller`, `dto`, e `config`, promovendo alta coesão e baixo acoplamento. | 10% |

### Configuração do Banco de Dados

O projeto está configurado para usar o **MySQL**. Antes de rodar, certifique-se de que o MySQL esteja ativo. As configurações de conexão estão no arquivo `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/taskmanager_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=root
```

### Como Rodar o Projeto

1.  **Pré-requisitos:** Java 21, Maven, MySQL.
2.  **Compilação:** Navegue até a pasta raiz do projeto (`taskmanager`) e execute:
    ```bash
    ./mvnw clean install
    ```
3.  **Execução:**
    ```bash
    ./mvnw spring-boot:run
    ```
A API estará disponível em `http://localhost:8080`.
