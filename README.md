# ⚡ eTroca API — Backend de Trocas Colaborativas

<p align="center">
  <img src="https://img.shields.io/badge/Spring_Boot-6CC24A?style=for-the-badge&logo=spring&logoColor=white" />
  <img src="https://img.shields.io/badge/Java-007396?style=for-the-badge&logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/JWT-000000?style=for-the-badge&logo=json-web-tokens&logoColor=white" />
</p>

---

## 🎯 Sobre o Projeto

O **eTroca** é uma API RESTful desenvolvida para ser o **core** de um aplicativo de trocas colaborativas. O foco está em **segurança**, **organização** e **escala**, utilizando **Spring Boot** + **Spring Security**, com autenticação baseada em **JWT (JSON Web Token)**.

---

## ✨ Funcionalidades

* 🔒 **Autenticação e Autorização**
  Login e registro com senha criptografada (BCrypt) e sessão **STATELESS** via JWT.

* 👤 **Gestão de Usuário**
  Consulta de perfil do usuário autenticado.

* 📝 **Posts de Troca**
  CRUD de posts (Create, Read e Delete), feed geral e listagem de posts do próprio usuário.

* 🖼️ **Upload de Imagens**
  Upload e armazenamento local de imagens em `/uploads`.

* 🤝 **Interesse em Posts**
  Marcar e desmarcar interesse em posts de outros usuários.

* 🌐 **Configuração Web**
  CORS configurado para integração com frontend (`http://localhost:3000`) e liberação dos arquivos de upload.

---

## 🛠️ Stack Tecnológica

* **Backend:** Java 17+, Spring Boot 3.x, Spring Security, Spring Data JPA
* **Segurança:** JWT, BCrypt
* **Build & Utilitários:** Maven, Lombok
* **Banco de Dados:** PostgreSQL / MySQL (ou outro compatível com JPA)

---

## ⚙️ Configuração e Execução

### Pré-requisitos

* Java JDK 17+
* Maven
* Banco de Dados configurado

### 1️⃣ Clonar o Repositório

```bash
git clone https://github.com/seu-usuario/eTroca-api.git
cd eTroca-api
```

### 2️⃣ Configurações Importantes

* 🔑 **JWT Secret**
  Recomenda-se mover a chave secreta do `JwtService` para uma variável de ambiente.

* 🗄️ **Banco de Dados**
  Configure o `application.properties` ou `application.yml`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/etroca
spring.datasource.username=usuario
spring.datasource.password=senha
spring.jpa.hibernate.ddl-auto=update
```

* 🖼️ **Uploads**
  A API cria automaticamente a pasta `/uploads`. Garanta permissão de escrita.

### 3️⃣ Executar a Aplicação

```bash
./mvnw spring-boot:run
```

📍 API disponível em: `http://localhost:8080`

---

## 🗺️ Endpoints da API

Todos os endpoints são prefixados com `/api`.

### 🔐 Autenticação — `/api/auth`

| Método | Endpoint  | Descrição                               | Auth |
| ------ | --------- | --------------------------------------- | ---- |
| POST   | /register | Registro de novo usuário                | ❌    |
| POST   | /login    | Login e retorno do JWT (cookie + body)  | ❌    |
| GET    | /me       | Perfil do usuário autenticado (UserDTO) | ✅    |

---

### 📰 Posts — `/api/posts`

| Método | Endpoint           | Descrição                             | Auth |
| ------ | ------------------ | ------------------------------------- | ---- |
| GET    | /feed              | Lista de posts do feed                | ✅    |
| GET    | /my-posts          | Posts criados pelo usuário            | ✅    |
| POST   | /create            | Criação de post (multipart/form-data) | ✅    |
| DELETE | /{postId}          | Deleta post (somente criador)         | ✅    |
| POST   | /{postId}/interest | Marca/desmarca interesse no post      | ✅    |

---

## 🛡️ Segurança (JWT)

A segurança é baseada em um `OncePerRequestFilter` (`JwtAuthenticationFilter`) que intercepta todas as requisições protegidas.

O `JwtService` é responsável por:

* Gerar tokens JWT com `email` (subject) e `userId` (claim)
* Validar assinatura e expiração (24h)
* Extrair dados para autenticação do usuário

📌 Rotas públicas: **/login** e **/register**
📌 Demais rotas exigem token válido

---

## 🚀 Status do Projeto

🟢 Em desenvolvimento / evolução contínua

Sugestões, melhorias e PRs são muito bem-vindos 😄
