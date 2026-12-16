# 🌱 Spring Overview Lab

## 🎯 Purpose

Welcome to Core Spring!

In this lab, you will explore the Reward Dining reference application and
prepare to use Spring Framework features throughout the course. You will
implement the central application service with plain Java and verify it with an
isolated JUnit test.

This lab uses the core application in the **dining-rewards** project. No Spring
configuration is involved: you will use plain Java objects and test stubs.

## 📚 Learning Outcomes

What you will learn:

- Project structure
- Core RewardNetwork Domain and API
- Basic interaction of the key components within the domain.

Specific subjects you will gain experience with:

- You will see that the application logic will be clean and not coupled with
  infrastructure APIs.
- You will understand that you can develop and unit test your business logic
  without using Spring.
- In later labs, you will see that the code you develop in this lab will be
  directly runnable in a Spring environment without change.

Estimated time: 30 minutes.

## 💼 Use Case

Once you will have familiarized yourself with the tools and the application
domain, you will implement and test the Rewards Network application using Plain
Old Java Objects (POJOs).

Have fun with the steps below, and remember the goal is to get comfortable with
the tools and application concepts.

## 🧭 Instructions

### Review Rewards Application

#### TODO-01: Review the Reward Dining Domain

Read [Rewards Reference Domain](../rewards-reference-domain.md).

Trace the business flow from a dining transaction through the account,
restaurant, and reward repository components.

### Review Dependencies

#### TODO-02: Review the Project Dependencies

Run:

```shell
./gradlew dependencies
```

Review the runtime and test dependency trees. For this lab, the important test
dependencies are JUnit Jupiter and the JUnit Platform launcher from
`../../build.gradle`.

Notice that this project does not use Spring dependencies yet. It is
intentionally a plain Java implementation that can be tested without
infrastructure or application configuration.

#### TODO-03: Review the Common Types

Explore these packages under `../../src/main/java/common`:

- `common.money.MonetaryAmount` represents a monetary value with a fixed
  two-decimal scale.
- `common.money.Percentage` represents a percentage.
- `common.datetime.SimpleDate` represents a date without depending on a database
  or framework.

Find their methods and factory methods. You will use `MonetaryAmount` and
`Percentage` indirectly through the account and restaurant domain objects.

### Review Reward Application Domain and API

The section introduces the Reward Network application domain before covering
Spring configuration.

The application consists of multiple components that work together to reward
accounts for dining at restaurants. Most components are already implemented in
the lab, but the central RewardNetwork component is left for you to implement.

#### TODO-04: Review the Public API and Implementation

```mermaid
    classDiagram
    class RewardNetwork {
        <<interface>>
        +rewardAccountFor(Dining)
    }

    class RewardNetworkImpl

    RewardNetworkImpl ..|> RewardNetwork
```

Navigate into the `../../src/main/java` source folder and you will see the root
`rewards` package. Within that package you will find the `RewardNetwork`
Java interface definition.

The classes inside the root `rewards` package fully define the public interface
for the application, with `RewardNetwork` being the central element. Open the
`RewardNetwork` interface and review it. Expand the `rewards.internal` package
and open the implementation class `RewardNetworkImpl`.

#### TODO-05: Review the `RewardNetworkImpl` configuration logic

The `RewardNetworkImpl` should rely on three supporting data access services
called 'Repositories' to do its job. These include:

1. An `AccountRepository` to load `Account` objects to make benefit
   contributions to.
2. A `RestaurantRepository` to load `Restaurant` objects to calculate how much
   benefit to reward an account for dining.
3. A `RewardRepository` to track confirmed reward transactions for accounting
   and reporting purposes.

![Class Diagram](../diagrams/class-diagram.excalidraw.png)

- Locate the single constructor and notice all three dependencies are injected
  when the `RewardNetworkImpl` is constructed.

### Implement the `RewardNetworkImpl` Application Logic

#### TODO-06: Review the Sequence Diagram

- Review the given `RewardNetworkImpl.rewardAccountFor(Dining)` implementation.
  It does not do anything at the moment.
- Review the following sequence diagram for implementing
  `RewardNetworkImpl.rewardAccountFor(Dining)`

![Sequence Diagram](../diagrams/sequence-diagram.excalidraw.png)

You should not need to use operator `new` in your code. Everything you need is
returned by the methods you use. The interaction diagram does not show what each
call returns, but most of them return something.

#### TODO-07: Write code for rewarding an account according to the sequence diagram above

- Implement the application logic necessary to complete the
  `rewardAccountFor(Dining)` operation, delegating to your dependencies
  (accountRepository , restaurantRepository , rewardRepository ) as you go.
- Get the credit card and merchant number from the `Dining` object.

#### TODO-08: Return the corresponding reward confirmation

- Set the return value of the `rewardAccountFor(Dining)` operation to the
  `RewardConfirmation` returned by `rewardRepository.confirmReward()` operation.

### Unit Test the `RewardNetworkImpl` Application Logic

How do you know the application logic you just wrote actually works? You do not,
not without a test that proves it. In this step you will review and run an
automated JUnit test to verify what you just coded is correct.

#### TODO-09: Review the Unit Test Setup

- Navigate into the `../../src/test/java` source folder and you will see the
  root
  `rewards` package. All tests for the rewards application reside within this
  tree at the same level as the source they exercise.
- Drill down into the `rewards.internal` package, and you will see
  `RewardNetworkImplTest`, the JUnit test for your `RewardNetworkImpl` class.
- Review the `setUp()` method, the 'stub' repositories have been created and
  injected into the `RewardNetworkImpl` class using the constructor

#### TODO-10: Run the `testRewardForDining()` test

- Review `testRewardForDining()` method. It is the only test method in the
  `RewardNetworkImplTest` . It is initially disabled. It calls
  `rewardNetwork.rewardAccountFor(Dining)` and then makes assert statements to
  evaluate the result of calling this method. In this way the unit test is able
  to construct an instance of `RewardNetworkImpl` using the stub objects as
  dependencies and verify that the logic you implemented functions as expected.
- Enable `testRewardForDining()` by removing the `@Disabled` annotation.
- Run the `RewardNetworkImplTest` test within your IDE.
- You should have successful test. If you do not, review your
  `RewardNetworkImpl.rewardAccountFor(Dining)` implementation.

## ✅ Summary

You have just developed and unit tested a component of a realistic Java
application, exercising application behavior successfully in a test environment.
You used stubs to test your application logic in isolation, without involving
external dependencies such as a database or Spring. And your application logic
is clean and decoupled from infrastructure APIs.


