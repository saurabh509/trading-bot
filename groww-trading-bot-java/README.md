# Groww Trading Bot (Java)

A Java 21 and Spring Boot starter for a modular trading application. The default implementation is paper trading only. The Groww adapter is intentionally a non-operational placeholder: do not assume a live integration is available until the current official Groww API documentation, supported endpoints, authentication flow, permissions and terms have been verified.

## Requirements

- JDK 21+
- Maven 3.9+

## Run

```bash
mvn clean test
mvn spring-boot:run
```

The application starts on `http://localhost:8080`. Health check: `GET /actuator/health`.

## Try a paper order

```bash
curl -X POST http://localhost:8080/api/v1/orders \
  -H 'Content-Type: application/json' \
  -d '{"symbol":"TEST","side":"BUY","quantity":2,"limitPrice":125.50}'
```

The response is simulated and does not reach Groww or any exchange. The starter risk limits are intentionally conservative and configurable in `src/main/resources/application.yml`.

## Structure

- `domain`: immutable request, response and market-data records
- `strategy`: strategy contract and example SMA crossover
- `risk`: pre-trade validation
- `broker`: broker abstraction
- `broker/paper`: simulated broker, active by default
- `broker/groww`: live adapter placeholder, not implemented
- `service`: order orchestration
- `controller`: REST API

## Safety and limitations

- Paper trading is the only working execution mode.
- Do not activate the `live` profile. The Groww adapter deliberately throws an exception and does not submit orders.
- No API credentials, account identifiers or personal information are included.
- The SMA crossover is an educational example, not investment advice or a profitable strategy claim.
- Before any live trading implementation, verify the current official Groww API documentation and terms, add secure secret management, idempotency, order-state reconciliation, market-hours checks, audit logging, kill switch, exposure limits and extensive paper/backtesting.
- This starter does not provide market data ingestion, portfolio persistence, backtesting or production-grade authentication.

## Configuration

Risk controls are configured with `trading.risk.max-order-quantity` and `trading.risk.max-order-value`. Keep the application in its default paper profile while developing.
