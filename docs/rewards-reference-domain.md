# 🍽️ Rewards Reference Domain

## 🎯 Purpose

This repository uses the **Reward Dining** domain as the real-world context for
the Spring Framework Essentials labs. The same application evolves across the
course, giving students a consistent codebase for practicing core Spring
concepts.

## 💡 Domain Concept

Reward Dining is a restaurant "frequent diner" program. When a member dines at a
participating restaurant and pays with a registered credit card, the network
calculates a reward and contributes it to the member's account.

Rewards are monetary contributions that can be distributed across an account's
beneficiaries (for example, a savings account shared by family members).

## 🧩 Reward Dining Domain Applications

### The Reward Application

The core application processes dining transactions and rewards eligible
accounts.

Typical flow:

1. A member dines at a participating restaurant using a registered credit card.
2. Dining transactions are collected in a periodic batch file.

```text
AMOUNT    CREDIT_CARD_NUMBER    MERCHANT_NUMBER    DATE
----------------------------------------------------------
100.00  1234123412341234    1234567890      12/29/2010
49.67   1234123412341234    0234567891      12/31/2010
100.00  1234123412341234    1234567890      01/01/2010
27.60   2345234523452345    3456789012      01/02/2010
```

3. A standalone `DiningBatchProcessor` reads each record and submits it to the
   rewards application.

### Public API Interface

The main entry point is the `RewardNetwork` service:

```java
public interface RewardNetwork {
    RewardConfirmation rewardAccountFor(Dining dining);
}
```

`rewardAccountFor(Dining)` returns a `RewardConfirmation` describing the
confirmed reward, including the contribution amount and how it was distributed.

![Client Interaction](./diagrams/client-interaction.excalidraw.png)

## ⚙️ Internal Application Implementation

The `RewardNetwork` implementation delegates to domain objects to carry out a
`rewardAccountFor(Dining)` transaction.

- A `Restaurant` is responsible for calculating the benefit eligible to an
  account for a dining.
- An `Account` is responsible for distributing the benefit among its
  beneficiaries as a "contribution".

![Application Flow](./diagrams/application-flow.excalidraw.png)

The `RewardNetwork` asks the `Restaurant` to calculate how much benefit to
award, then contributes that amount to the `Account`. For convenience
the [common](../src/main/java/common) package contains a number of helper
classes:

- `MonetaryAmount` wraps a `BigDecimal` and holds an amount to 2 decimal places.
- `Percentage` wraps a `BigDecimal` and holds a percentage to 2 decimal places.

### Supporting Reward Network Components

Account and restaurant information are stored in a persistent form inside a
relational database. The `RewardNetwork` implementation delegates to supporting
data access components called 'Repositories' to load `Account` and `Restaurant`
objects from their relational representations.

- An `AccountRepository` is used to find an `Account` by its credit card number.
- A `RestaurantRepository` is used to find a `Restaurant` by its merchant
  number.
- A `RewardRepository` is used to track confirmed reward transactions for
  accounting purposes. It holds the same data as the `RewardConfirmation` in the
  diagram (Figure 5) above.

## 🗃️ Reward Dining Database Schema

![Database schema](./diagrams/database-schema.excalidraw.png)

Tests run against a database populated with sample accounts and restaurants.
There are 2 scripts provided, they are available as classpath resources:

- [schema.sql](../src/test/resources/db/schema.sql) - creates the necessary
  tables, and
- [data.sql](../src/test/resources/db/data.sql) - adds test data
