# Jackpot Service

## Quick Start

### Prerequisites
- Java 17
- Maven 3.8+

### Run Application
```bash
mvn spring-boot:run
```

### Run Tests
```bash
mvn clean test
```

### Access H2 Console
```
http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:jackpotdb
User: root
Password: (empty)
```

### Initial Data

The application includes a `data.sql` file that automatically initializes two jackpots at startup:
- JACKPOT_FIXED (Fixed Percentage contribution and reward)
- JACKPOT_VARIABLE (Variable Percentage contribution and reward)

## Architecture: Strategy + Resolver Pattern

The system uses two resolvers to map types to strategies:
- ContributionStrategyResolver
- RewardStrategyResolver

Follows the Open-Closed Principle.

## REST API

### POST /api/bets

Publishes and processes a bet, calculating the contribution to the jackpot pool.

**Request:**
```json
{
  "betId": "BET-1",
  "userId": "USER-1",
  "jackpotId": "JACKPOT_FIXED",
  "amount": 100
}
```

**Response:** `202 Accepted`

### GET /api/bets/{betId}/evaluate

Evaluates whether the bet wins the jackpot and returns the reward information.

**Response (Winner):**
```json
{
  "betId": "BET-1",
  "jackpotId": "JACKPOT_FIXED",
  "jackpotWin": true,
  "rewardAmount": 1200
}
```

**Response (Non-Winner):**
```json
{
  "betId": "BET-1",
  "jackpotId": null,
  "jackpotWin": false,
  "rewardAmount": 0
}
```