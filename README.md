# 🛒 Carrinho API

API REST de carrinho de compras desenvolvida com Spring Boot.

## 🚀 Funcionalidades

- Adicionar produto ao carrinho
- Listar produtos
- Remover produto por ID
- Calcular total
- Aplicar desconto
- Limpar carrinho

## 🧪 Endpoints

POST /carrinho/adicionar  
GET /carrinho  
DELETE /carrinho/{id}  
GET /carrinho/total  
GET /carrinho/desconto  
DELETE /carrinho/limpar

## 📦 Exemplo de requisição

```json
{
  "produto": {
    "id": 1,
    "nome": "Camiseta",
    "preco": 50.0
  },
  "quantidade": 2
}