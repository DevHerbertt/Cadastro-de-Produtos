# 🛍️ Cadastro de Produtos com Java e Spring Boot

Este projeto é uma API RESTful de cadastro de produtos desenvolvida com **Java** e **Spring Boot**. Cada linha de código escrita representou uma nova descoberta no meu crescimento como desenvolvedor.

## 🚀 Funcionalidades

A aplicação permite realizar as seguintes operações via HTTP:

- **GET** – Buscar dados da loja 📦  
- **POST** – Criar novos produtos 🛒  
- **PUT** – Atualizar dados existentes ✏️  
- **DELETE** – Remover registros ❌

### 🧠 Lógica de negócio

Se um produto com o **mesmo nome** já existir no banco, a API:

- **Não duplica** o registro
- Apenas **incrementa a quantidade** em +1

Essa verificação torna o sistema mais eficiente e evita inconsistências nos dados.

## 🛠️ Tecnologias Utilizadas

- ✅ Java
- ✅ Spring Boot
- ✅ MapStruct
- ✅ Lombok
- ✅ MySQL
- ✅ Docker
- ✅ Postman (para testes de API)

## 🧪 Testes com Postman

Todos os endpoints foram testados usando o **Postman**, garantindo o funcionamento correto da API. Você pode importar a collection manualmente ou criar suas próprias requisições seguindo os métodos HTTP descritos acima.

## 🐳 Ambiente com Docker

O banco de dados **MySQL** roda em um **container Docker** local, facilitando o setup do ambiente.

## 📦 Como clonar o projeto

```bash
git clone https://github.com/seu-usuario/seu-repositorio.git
