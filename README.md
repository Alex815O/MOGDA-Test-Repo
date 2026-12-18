# MOGDA-Test-Repo
This is AI generated Java Project which includes common Java Strucuters. It is used for testing for another proejct in relation with the Lecture Management Of Graph Data from TU Wien. 

## Coffee Shop demo API

Demo project: a Spring Boot REST API for an online coffee shop (Java 21, Spring Boot 3.5.7, Maven).

### Build, test, run

```
mvn test                 # run the test suite
mvn spring-boot:run      # start the API on http://localhost:8080
```

### Endpoints

| Method | Path | Description |
|---|---|---|
| GET | `/api/menu` | List all menu items (coffees and pastries) |
| GET | `/api/menu/{id}` | Get one menu item (404 if unknown) |
| GET | `/api/orders` | List all orders |
| GET | `/api/orders/{id}` | Get one order (404 if unknown) |
| POST | `/api/orders` | Place an order, returns 201 with the created order. Coffee items accept an optional `size` (`SMALL`/`MEDIUM`/`LARGE`) in each item, which adjusts the price |
| POST | `/api/orders/{id}/cancel` | Cancel an order (409 if already ready/completed/cancelled) |

### Example

```
curl http://localhost:8080/api/menu
curl -X POST http://localhost:8080/api/orders \
  -H 'Content-Type: application/json' \
  -d '{"items": [{"menuItemId": "coffee-latte", "quantity": 2, "size": "LARGE"}, {"menuItemId": "pastry-croissant", "quantity": 1}]}'
```

