# Groww Trading Bot (Java)

A Java 21 / Spring Boot starter for an extensible trading system. It starts in **paper trading mode**. The Groww adapter is intentionally a placeholder until the exact supported Groww API access method and current API contract are confirmed.

## Architecture

- `strategy`: produces trade signals (example SMA crossover).
- `risk`: validates proposed orders before execution.
- `broker`: broker abstraction and paper implementation.
- `groww`: isolated adapter boundary for future Groww integration.
- `execution`: coordinates strategy, risk checks and order placement.
- `api`: small REST surface for health and manual paper order testing.

## Run

Requirements: JDK 21 and Maven 3.9+.

```bash
mvn spring-boot:run
```

Health check: `GET http://localhost:8080/actuator/health`

Paper order example:

```bash
curl -X POST http://localhost:8080/api/orders/paper \
  -H 'Content-Type: application/json' \
  -d '{"symbol":"RELIANCE","side":"BUY","quantity":1,"referencePrice":1400.00}'
```

## Safety defaults

- Paper broker is the only registered broker implementation.
- No live order endpoint is exposed.
- Risk checks reject non-positive quantity or price and orders above configured notional limit.
- Never commit API keys, access tokens or other secrets.
- Before enabling live trading, implement authentication, idempotency, order-state reconciliation, market-hours checks, kill switch, audit logs, and explicit user confirmation.

## Next milestones

1. Add market-data abstraction and historical candle model.
2. Add deterministic strategy tests and backtesting.
3. Add persistent orders/positions (PostgreSQL).
4. Confirm Groww's current API access and Java integration approach; implement `GrowwBroker` only against documented endpoints.
5. Add live trading behind a separate profile and explicit enable flag, after paper testing.

## Author & Maintenance

This project is independently developed and maintained by Saurabh Badgujar. I am responsible for its architecture, implementation, enhancements, and ongoing maintenance.