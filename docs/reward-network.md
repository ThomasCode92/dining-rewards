# Reward Network

## Reward Application Domain

![Class Diagram](./diagrams/class-diagram.excalidraw.png)

The `RewardNetwork` is responsible for carrying out `rewardAccountFor(Dining)`
operations. It is an interface.

`RewardNetworkImpl` relies on three supporting data access services called
'_Repositories_' to do its job. These include:

- An `AccountRepository` to load `Account` objects to make benefit contributions
  to.
- A `RestaurantRepository` to load `Restaurant` objects to calculate how much
  benefit to reward an account for dining.
- A `RewardRepository` to track confirmed reward transactions for accounting and
  reporting purposes.

## Application Logic

![Sequence Diagram](./diagrams/sequence-diagram.excalidraw.png)