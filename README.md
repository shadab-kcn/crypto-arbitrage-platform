# Crypto Arbitrage Platform
A Java 17 + Spring Boot REST API that compares entered cryptocurrency prices across exchanges and calculates an illustrative price spread.

## Features
- Add exchange prices for a cryptocurrency.
- List stored prices.
- Find the lowest-price exchange and highest-price exchange for a symbol.
- H2 database for quick local testing; optional MySQL profile.
- Input validation and basic error responses.

## Run
Install JDK 17+ and Maven, then run `mvn spring-boot:run`.
The API runs at http://localhost:8080.

Insert fictional sample data:
`curl -X POST http://localhost:8080/api/demo-data`

Check BTC:
`curl http://localhost:8080/api/opportunities/BTC`

## Endpoints
- `GET /api/prices` — list prices
- `POST /api/prices` — add a price; JSON example: `{"symbol":"BTC","exchangeName":"DemoExchangeC","price":67120.50}`
- `GET /api/opportunities/{symbol}` — compare min and max saved prices
- `POST /api/demo-data` — insert demo rows if database is empty

## MySQL option
Set `DB_USERNAME` and `DB_PASSWORD`, then run with the `mysql` profile:
`mvn spring-boot:run -Dspring-boot.run.arguments=--spring.profiles.active=mysql`

## Important limitations
This is an educational prototype. It uses manually entered/demo prices; it does not connect to live exchange APIs or execute trades. The displayed spread excludes trading fees, withdrawal fees, slippage, liquidity and transfer delays. It is not a recommendation to trade.

## GitHub
Suggested repository name: `crypto-arbitrage-platform`
Suggested description: `A Spring Boot REST API for comparing cryptocurrency prices across exchanges and calculating illustrative arbitrage spreads.`
