# 🌿 Espaço de Psicologia — API REST (Backend)

API RESTful desenvolvida em **Java** com **Spring Boot** para gerenciamento de usuários do sistema **Espaço de Psicologia**, estruturada em arquitetura em camadas (`Entity`, `Repository`, `Service` e `Controller`).

---

## 🚀 Tecnologias Utilizadas

* **Java 17+** & **Spring Boot**
* **Spring Web** (Exposição de endpoints REST e respostas HTTP)
* **Spring Data JPA** (Mapeamento objeto-relacional e persistência)
* **H2 Database** (Banco de dados em memória para desenvolvimento e testes)
* **Lombok** (Redução de código boilerplate)
* **Maven** (Gerenciamento de dependências e build)

---

## 🧩 Arquitetura do Projeto

```text
br.edu.ifba.espacopsicologiaapi
├── controller   # Endpoints REST (@RestController)
├── entity       # Entidades JPA (@Entity)
├── repository   # Interfaces de acesso a dados (JpaRepository)
└── service      # Regras de negócio e validações (@Service)