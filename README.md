# Screenmatch Frases API

API REST desenvolvida com Java e Spring Boot para fornecer frases aleatórias de séries.

Este projeto funciona em conjunto com o frontend disponível em:
https://github.com/jacqueline-oliveira/3356-java-desafio-front

## 📋 Sobre o projeto

A aplicação disponibiliza um endpoint que retorna uma frase aleatória armazenada em um banco de dados MySQL.

Cada frase contém:
- Título da série
- Frase
- Personagem
- URL do pôster

O frontend consome essa API para exibir frases aleatórias ao usuário.

## 🚀 Tecnologias utilizadas

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven

## ⚙️ Configuração

```properties
spring.datasource.url=jdbc:mysql://${DB_HOST}/screenmatch_frases
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASSWORD}
```

Variáveis necessárias:

- DB_HOST
- DB_USER
- DB_PASSWORD

## ▶️ Executando

```bash
./mvnw spring-boot:run
```

ou

```bash
mvn spring-boot:run
```

## 🔗 Endpoint

### Obter frase aleatória

```http
GET /series/frases
```

Resposta:

```json
{
  "titulo": "Stranger Things",
  "frase": "Amigos não mentem",
  "personagem": "Eleven",
  "poster": "https://..."
}
```

## 🎨 Frontend

Frontend oficial do desafio:

https://github.com/jacqueline-oliveira/3356-java-desafio-front

## 📚 Objetivo

Praticar:
- APIs REST com Spring Boot
- Persistência com JPA
- Integração com MySQL
- Comunicação Frontend e Backend
