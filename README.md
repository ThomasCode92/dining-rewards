# 🍴🏆 Dining Rewards

> This application is based on
> the [Spring Framework Essentials](https://spring.academy/courses/spring-framework-essentials)
> course by Spring Academy. It is a sample application that demonstrates the use
> of Spring Framework features such as _Java Configuration_, _Component
> Scanning_,
> _AOP_, and more.

## ☑️ Prerequisites

- JDK 25, can be installed using [sdkman](https://sdkman.io/)
- Gradle, or use the provided `gradle` wrapper
- An IDE, preferably IntelliJ IDEA, with Java and Gradle support

### 🪝 GitHooks

To automatically format staged files before committing and enforce commit
message conventions, you can set up some pre-commit hooks by running the
following commands in your terminal:

```shell
chmod +x scripts/*.sh .githooks/*
git config core.hooksPath .githooks
```

For more information, refer to
the [Code Quality documentation](./docs/code-quality.md).

## 🧩 Core Application

To learn about the core application, refer to
the [Reward Network documentation](./docs/reward-network.md) which explains the
main components and their interactions within the Dining Rewards application.

## 🤖 AI Usage

### 🦺 Agent Harness

The [opencode.json](opencode.json) file in the root of the repository contains
the configuration for [OpenCode](https://opencode.ai/). It enables an AI agent
to assist with the course. The agent is configured to provide guidance and
explanations related to the Spring Framework, focusing on core concepts rather
than Spring Boot features. 