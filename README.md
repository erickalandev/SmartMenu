# SmartMenu 🍣

Sistema de gestão operacional para restaurantes baseado em QR Code, desenvolvido com **Java 21**, **Spring Boot**, **DDD (Domain-Driven Design)**, **JWT**, **Flyway**, **MySQL** e **Docker**.

O SmartMenu permite que clientes realizem pedidos diretamente pela mesa através de um QR Code, enquanto restaurante e gerente acompanham toda a operação de forma digital.

---

# Tecnologias Utilizadas

- Java 21
- Spring Boot
- Spring Security
- JWT
- JDBC
- MySQL
- Flyway
- Swagger / OpenAPI
- Docker
- Docker Compose

---

# Arquitetura

O projeto foi desenvolvido utilizando conceitos de **DDD** e **Clean Architecture**.

Principais contextos:

```text
atendimento
gerenciamento
pedidos
restaurante
shared
infrastructure
```

Principais agregados:

- Restaurante
- Mesa
- Cardápio
- Comanda
- Pedido
- Gerente

---

# Clonando o Projeto

```bash
git clone https://github.com/seu-usuario/smartmenu.git

cd smartmenu
```

---

# Configuração

Crie um arquivo `.env` na raiz do projeto:

```env
DATABASE_USERNAME=
DATABASE_PASSWORD=
DATABASE_ROOT_PASSWORD=
JWT_SECRET=
SPRING_PROFILES_ACTIVE=
```

---

# Executando com Docker

Construir as imagens e iniciar os containers:

```bash
docker compose up --build
```

Para executar novamente após o primeiro build:

```bash
docker compose up
```

Para parar os containers:

```bash
docker compose down
```

Para remover também o banco de dados persistido:

```bash
docker compose down -v
```

---

# Endereços da Aplicação

## Swagger

```text
http://localhost:8080/api/swagger
```

## OpenAPI

```text
http://localhost:8080/api/api-docs
```

## Banco de Dados

```text
Host: localhost
Porta: 3307
Banco: smartmenu
Usuário:
Senha: 
```

---

# Como Utilizar o SmartMenu

O projeto não possui interface gráfica.

Toda a interação é realizada através do Swagger.

---

# Etapa 1 - Gerente

## Criar gerente

Cadastrar um gerente no sistema.

## Login

Realizar autenticação:

```http
POST /v1/autenticacao/login
```

Copiar o token JWT retornado.

Clique em:

```text
Authorize
```

e informe o token para acessar os endpoints protegidos.

---

# Etapa 2 - Cardápio

## Criar itens do cardápio (MASTER)

```http
POST /v1/cardapio/cadastrar
```

## Criar mesas (MASTER)

```http
POST /v1/mesa/criar
```

## Consultar cardápio

```http
GET /v1/cardapio/consultar
```

---

# Etapa 3 - Comanda e Pedido

## Abrir comanda

```http
POST /v1/comanda/abrir
```

A mesa passa para o estado:

```text
OCUPADA
```

## Criar pedido

```http
POST /v1/pedido/criar
```

O pedido é associado à comanda ativa da mesa.

---

# Etapa 4 - Pedido e Restaurante

## Finalizar pedido

Representa o momento em que a cozinha conclui o preparo.

```http
PATCH /v1/pedido/finalizar
```

## Entregar pedido

Representa o momento em que o pedido chega à mesa.

```http
PATCH /v1/pedido/entregar
```

---

# Etapa 5 - Gerente e Comanda

## Fechar comanda

```http
PATCH /v1/comanda/fechar
```

Ao fechar:

```text
Comanda encerrada
Mesa liberada
Valor consolidado
```

---

# Etapa 6 - Restaurante

## Consultar mesas

```http
GET /v1/restaurante
```

Permite visualizar:

- Mesas disponíveis
- Mesas ocupadas

## Consultar pedidos

Visualizar os pedidos associados às comandas do restaurante.

---

# Etapa 7 - Gerente e Financeiro

## Consultar faturamento

```http
GET /v1/faturamento
```

Retorna informações financeiras baseadas nas comandas fechadas.

---

# Segurança

A autenticação utiliza JWT.

Fluxo:

```text
Login
 ↓
JWT
 ↓
Authorize no Swagger
 ↓
Acesso aos endpoints protegidos
```

As senhas dos gerentes são armazenadas utilizando hash seguro (BCrypt).

---

# Banco de Dados

As tabelas são criadas automaticamente pelo Flyway durante a inicialização da aplicação.

Principais entidades persistidas:

```text
mesa
comanda
pedido
item_pedido
item_cardapio
gerente
comanda_pedido
```

---

# Futuras Evoluções

- Perfis distintos de acesso (GERENTE e MASTER)
- Reserva de mesas
- Dashboard gerencial
- Frontend Web
- Aplicativo Mobile
- Relatórios avançados
- Integração com meios de pagamento

---

# Autor

**Erick Alan Oliveira Moura**

Projeto acadêmico desenvolvido para aplicação prática dos conceitos de:

- Event Storming
- Domain-Driven Design (DDD)
- Clean Architecture
- APIs REST
- Docker
- Segurança com JWT
