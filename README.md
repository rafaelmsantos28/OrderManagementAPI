![Java](https://img.shields.io/badge/Java-25-orange) ![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.0-green) ![Docker](https://img.shields.io/badge/Docker-Compose-blue) ![Postgres](https://img.shields.io/badge/Postgres-15-lightgrey) 

# Order Management API


Projeto feito para o curso "Desenvolvimento de APIs REST com Java e Spring Boot" da DIO.

Seu objetivo é aplicar Design Patterns (GoF), princípios SOLID e conceitos de Domain-Driven Design (DDD) para resolver problemas de regras de negócio, como fluxos de status, cálculo de fretes e processamento de pagamentos.

<br>

## Tecnologias usadas

- Java 25 & Spring Boot 3 
- Spring Data JPA
- PostgreSQL
- Docker & Docker Compose
- Lombok
- Swagger / OpenAPI
- JUnit 5 & Mockito

<br>

## Arquitetura e Design Patterns

Os padrões implementados foram:
### 1. State Pattern (Gestão de Status)

> Um pedido não pode ser enviado se não for pago e nem pode ser cancelado se ja foi entregue. 

Portanto, **cada estado do pedido** (`Created`, `Paid`, `Shipped`, `Delivered`, `Canceled`) é uma classe que implementa comportamentos específicos.

Sua vantagem é a eliminação de cadeias gigantes de `if (status == "PAID")` e encapsula a regra de mudança de status.


### 2. Strategy Pattern (Processamento de Pagamentos) 

> Uma loja pode aceitar MUITAS formas de pagamentos (Pix, Cartão, Boleto, etc) e cada uma delas tem uma lógica de validação diferente

Logo, temos uma interface chamada `PaymentStrategy` com implementações variadas, onde o Spring vai injetar a estratégia correta em tempo de execução com base no input do usuário. 

Isso facilita a adição de um novo método de pagamento sem alteração do código existente.


### 3. Observer Pattern (Notificações)

> Quando um pedido é pago, diversas ações devem ocorrer (envio de e-mail, baixar estoque, notificar logística).

Usando Spring Events (`ApplicationEventPublisher`), o pagamento dispara um evento e listeners reagem a ele. O serviço de pagamento, por exemplo, não tem conhecimento do serviço de e-mail.


### 4. Template Method (Cálculo de Frete)

> Regra do custo base do item muda dependendo se vamos retirar o produto no local ou se vamos receber ele pelos Correios.

Assim, temos uma classe abstrata `ShippingCalculator` que define o esqueleto do algoritmo e as subclasses implementam apenas os passos que variam.
 
<br>

## Como Rodar o Projeto

### Pré-requisitos
- Docker e Docker Compose instalados.
- Java 17 (apenas se for rodar fora do Docker).

### Passo a Passo

1. **Clone o repositório**
	```bash
	git clone [https://github.com/SEU-USUARIO/order-management-api.git](https://github.com/SEU-USUARIO/order-management-api.git)
	cd order-management-api
	```


2.  **Gere o artefato da aplicação**

	```bash
	./mvnw clean package -DskipTests
	```
    
3.  **Suba os containers (App + Banco de Dados)**
    
	```bash
	docker-compose up --build
	```
    
4.  **Acesse a Documentação** 

	Aguarde a inicialização e acesse o Swagger UI para testar os endpoints visualmente: **http://localhost:8080/swagger-ui.html**

<br>

## Teste dos Fluxos

Você pode usar o Swagger ou o Postman/Insomnia para:

1.  **Criar Pedido:** `POST /orders`
    -   _Retorna ID do pedido._
        
2.  **Simular Frete:** `GET /orders/{id}/shipping-preview?type=SEDEX`
    -   _Retorna o valor calculado via Template Method._
        
3.  **Pagar (Strategy + Observer):** `POST /orders/{id}/pay` (Body: `{"paymentMethod": "PIX"}`)
    -   _Muda status para PAID e dispara logs de notificação._
        
4.  **Enviar (State):** `POST /orders/{id}/ship`
    -   _Muda status para SHIPPED._
        
5.  **Entregar (State):** `POST /orders/{id}/deliver`
    -   _Muda status para DELIVERED._

<br>

## 📂 Estrutura de Pastas 

```
src/main/java/br/com/dio/OrderManagementAPI
│
├── api              # Controllers, DTOs, Exception Handlers
├── domain           
│   ├── model        # Entidades (Order, OrderItem)
│   ├── service      # Casos de uso
│   └── patterns     # Implementação dos Design Patterns
│       ├── state
│       ├── strategy
│       ├── observer
│       └── template
└── infrastructure   # Repository
```

## 👤 Eu

**Rafael Medeiros**

-   💼 [LinkedIn](https://www.google.com/search?q=https://linkedin.com/in/rafael-medeiros-santos/)
    
-   🐙 [GitHub](https://www.google.com/search?q=https://github.com/rafaelmsantos28)
    
-   📧 rafaelmedeirostrab@gmail.com
