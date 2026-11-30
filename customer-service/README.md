# Customer-Service

Microservice **Customer-Service** (gestion des clients), bounded context `Customer`.

## Style
- **CQRS** + **Event Sourcing** avec **Axon Framework 4.13** + **Axon Server**.
- Côté **command** : agrégat `@Aggregate Customer`, commandes `@CommandHandler`, `@EventSourcingHandler`.
- Côté **query** : projection `CustomerView` (MySQL), `@EventHandler`, `@QueryHandler`, `QueryGateway`.
- **MySQL** read model (`customer_db`, table `customers`).
- **Spring Cloud** : Eureka client + Spring Cloud Config.
- **Sécurité** : OAuth2/OIDC resource server (**Keycloak**).

## Structure
```
src/main/java/ma/enset/customer/
  CustomerServiceApplication.java
  command/   # CreateCustomer, UpdateCustomerDetails, ChangeCustomerAddress,
             # DeactivateCustomer, ReactivateCustomer, DeleteCustomer, @Aggregate Customer
  event/     # CustomerCreated, CustomerDetailsUpdated, CustomerAddressChanged,
             # CustomerDeactivated, CustomerReactivated, CustomerDeleted
  query/     # CustomerView, CustomerRepository, CustomerProjection,
             # CustomerQueryHandler, FindCustomerById, FindAllCustomers, FindCustomerByEmail
  rest/      # CustomerCommandController, CustomerQueryController, DTOs
  domain/    # Address (VO), CustomerStatus
  config/    # SecurityConfig
src/main/resources/
  application.yml
  schema.sql
```

## API REST
Commands :
- `POST   /customers`
- `PUT    /customers/{id}`
- `PUT    /customers/{id}/address`
- `POST   /customers/{id}/deactivate`
- `POST   /customers/{id}/reactivate`
- `DELETE /customers/{id}`

Queries :
- `GET /customers`
- `GET /customers/{id}`
- `GET /customers/by-email?email=...`

Actuator : `GET /actuator/health`, `/actuator/info`, `/actuator/metrics`.

> Toutes les routes (sauf health/info) exigent un Bearer JWT (Keycloak).

## Build / test
```bash
mvn clean verify
# ou via le wrapper à la racine du repo :
# ./mvnw -f customer-service/pom.xml clean verify
```

## Run (infra requise : MySQL, Axon Server, Eureka, Config Server, Keycloak)
```bash
mvn spring-boot:run
```
Variables d'environnement : `MYSQL_HOST`, `MYSQL_PORT`, `MYSQL_DATABASE`, `MYSQL_USERNAME`, `MYSQL_PASSWORD`,
`AXON_SERVER`, `AXON_SERVER_PORT`, `EUREKA_SERVER`, `CONFIG_SERVER_URI`, `KEYCLOAK_ISSUER_URI`, `SERVER_PORT`.

## Docker
```bash
docker build -t customer-service .
docker run -p 8081:8081 customer-service
```
