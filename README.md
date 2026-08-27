# product-api

Microsserviço responsável por gerenciar os produtos da aplicação (catálogo de produtos e categorias). Parte do sistema de compras composto também pelo `user-api`.

## Stack

- Java 17
- Spring Boot 4.1.0 (Web, Data JPA, Validation)
- PostgreSQL
- Flyway (migrations)
- Lombok
- Maven (packaging WAR)

## Configuração

- Schema do banco: `products`
- Porta: `8081`
- Configurações em [src/main/resources/application.properties](src/main/resources/application.properties)

Ajuste `spring.datasource.url`, `username` e `password` conforme o seu PostgreSQL local antes de rodar.

## Modelo de dados

- `products.category`: categorias de produtos (`id`, `nome`)
- `products.product`: produtos (`id`, `product_identifier`, `nome`, `descricao`, `preco`, `category_id` → FK para `category`)

As migrations ficam em `src/main/resources/db/migration`:
- `V1__create_category_table.sql`
- `V2__create_product_table.sql`
- `V3__insert_categories.sql` (categorias iniciais: Eletrônico, Móveis, Brinquedos)

## Como rodar

```bash
mvn spring-boot:run
```

A API sobe em `http://localhost:8081`.

## Endpoints

### Produtos (`/product`)

| Método | URL                          | Descrição                                  |
|--------|------------------------------|---------------------------------------------|
| GET    | /product                     | Lista todos os produtos                     |
| GET    | /product/pageable             | Lista produtos paginados                    |
| GET    | /product/category/{categoryId}| Lista produtos de uma categoria             |
| GET    | /product/{productIdentifier} | Busca produto pelo identificador            |
| POST   | /product                     | Cria um novo produto                        |
| POST   | /product/{id}                | Edita nome/preço de um produto existente    |
| DELETE | /product/{id}                | Remove um produto                           |

Exemplo de corpo para criação/edição de produto:

```json
{
  "productIdentifier": "tv",
  "nome": "TV",
  "preco": 1000,
  "descricao": "Uma TV",
  "category": {
    "id": 1
  }
}
```

### Categorias (`/category`)

| Método | URL           | Descrição                |
|--------|---------------|---------------------------|
| GET    | /category     | Lista todas as categorias |
| GET    | /category/{id}| Busca categoria por id    |

## Testes (Postman)

A collection de testes está em [postman/product-api.postman_collection.json](postman/product-api.postman_collection.json). Importe no Postman para testar todos os endpoints (inclui os cenários de sucesso e de erro descritos, como categoria inválida e campos obrigatórios ausentes).
