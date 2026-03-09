# Sistema-de-Pagamentos
# 🚀 TechVision API - Design Patterns com Spring Boot

Este projeto foi desenvolvido como parte de um desafio prático para aplicar **Padrões de Projeto (Design Patterns)** em Java utilizando **Spring Boot**.

A aplicação simula uma **API REST para gerenciamento e consulta de projetos** de uma empresa fictícia chamada **TechVision**.

O sistema permite consultar projetos por **nome** ou **status**, utilizando uma arquitetura organizada e boas práticas de desenvolvimento backend.

---

# 🧠 Design Patterns Utilizados

O projeto aplica diferentes padrões de projeto para melhorar organização, reutilização de código e flexibilidade da aplicação.

### Strategy Pattern

Permite alterar dinamicamente a estratégia de busca utilizada para consultar os projetos.

Exemplos:

* busca por **nome**
* busca por **status**

### Facade Pattern

Centraliza a lógica de negócio na camada de **Service**, simplificando o acesso às funcionalidades do sistema.

### Repository Pattern

Responsável por abstrair o acesso aos dados e simular um **banco de dados em memória**.

### Singleton

O repositório mantém uma única instância da lista de projetos durante toda a execução da aplicação.

---

# ⚙️ Tecnologias Utilizadas

* Java
* Spring Boot
* Maven
* REST API
* Programação Orientada a Objetos (POO)

---

# 📂 Estrutura do Projeto

```
src/main/java/com/techvision
│
├── controller
│   └── ProjectController.java
│
├── service
│   └── ProjectService.java
│
├── repository
│   └── ProjectRepository.java
│
├── model
│   └── Project.java
│
├── dto
│   └── ProjectDTO.java
│
├── strategy
│   ├── ProjectSearchStrategy.java
│   ├── SearchByNameStrategy.java
│   └── SearchByStatusStrategy.java
│
└── TechvisionApiApplication.java
```

---

# 🚀 Funcionalidades

* Consulta de projetos por **nome**
* Consulta de projetos por **status**
* Simulação de banco de dados em memória
* Arquitetura em camadas (Controller, Service, Repository)
* Implementação de múltiplos **Design Patterns**

---

# 🌐 Endpoints da API

### Buscar projeto por nome

GET /projects/name/{name}

Exemplo:

GET /projects/name/Portal Web

---

### Buscar projetos por status

GET /projects/status/{status}

Exemplo:

GET /projects/status/CONCLUIDO

---

# ▶️ Como executar o projeto

### 1️⃣ Clonar o repositório

```
git clone https://github.com/seu-usuario/techvision-api.git
```

### 2️⃣ Entrar na pasta do projeto

```
cd techvision-api
```

### 3️⃣ Executar a aplicação

```
mvn spring-boot:run
```

A aplicação será iniciada em:

```
http://localhost:8080
```

---

# 🎯 Objetivo do Projeto

O objetivo deste projeto é demonstrar na prática a aplicação de **Design Patterns em uma API REST com Spring Boot**, seguindo boas práticas de desenvolvimento backend em Java.

---

# 📚 Aprendizados

Durante o desenvolvimento deste projeto foram praticados conceitos como:

* Arquitetura em camadas
* Padrões de Projeto
* Criação de APIs REST
* Organização de código em projetos Java
* Boas práticas de desenvolvimento backend

---

# 👨‍💻 Autor

Desenvolvido por **Vinicius** durante estudos de Java e Engenharia de Software.
