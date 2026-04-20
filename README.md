# 💰 Sistema Bancário - API REST com Spring Boot

## 📌 Sobre o projeto
Este projeto é uma API REST de um sistema bancário simples, desenvolvida com o objetivo de praticar conceitos fundamentais de back-end utilizando Java e Spring Boot.

A aplicação permite realizar operações básicas como criação de contas, depósitos, saques e transferências entre contas, incluindo validações de regras de negócio, como saldo insuficiente.

---

## 🚀 Tecnologias utilizadas

- Java 21  
- Spring Boot  
- Spring Data JPA  
- Hibernate  
- PostgreSQL  
- Maven  
- Postman (para testes da API)

---

## 🧠 Conceitos aplicados

- Arquitetura em camadas (Controller, Service, Repository, Model)
- API REST
- CRUD completo
- Tratamento de exceções com @RestControllerAdvice
- Integração com banco de dados relacional
- Regras de negócio (validação de saldo)

---

## 📂 Estrutura do projeto


---

## 🔧 Funcionalidades

### ✔ Criar conta
POST /contas

### ✔ Listar contas
GET /contas

### ✔ Atualizar conta
PUT /contas/{id}

### ✔ Deletar conta
DELETE /contas/{id}

### ✔ Depositar
PUT /contas/depositar/{id}?valor=100

### ✔ Sacar
PUT /contas/sacar/{id}?valor=50

### ✔ Transferir
PUT /contas/realizar-transferencia?origem=1&destino=2&valor=100

---

## ⚠️ Regras de negócio

- Não é possível sacar ou transferir valores maiores que o saldo disponível
- Caso isso aconteça, o sistema retorna:

- ---

## 🧪 Testes

Os testes foram realizados utilizando o Postman, validando:

- Respostas HTTP (200, 400)
- Regras de negócio
- Persistência no banco de dados

---

## 🗄 Banco de dados

- PostgreSQL
- As informações das contas são armazenadas de forma persistente
- Integração feita com Spring Data JPA

---

## 📸 Demonstração

O projeto foi testado com:

- Requisições via Postman
- Visualização de dados no banco (pgAdmin)

---

## 🎯 Objetivo

Este projeto foi desenvolvido como parte do meu aprendizado em desenvolvimento back-end, com foco em construção de APIs REST, organização de código e aplicação de boas práticas.

---

## 📌 Autor

Kaique Siqueira  
Desenvolvedor Back-end em formação  
Java | Spring Boot | PostgreSQL  
São Paulo - SP
