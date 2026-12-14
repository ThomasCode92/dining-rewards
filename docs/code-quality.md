# ✨ Code Quality

## 🧹 Spotless

To ensure code quality and consistency, the project
uses [Spotless](https://github.com/diffplug/spotless) with
the [Palantir](https://github.com/palantir/gradle-baseline) Java formatter for
code formatting. The following commands can be used to check and apply
formatting:

```shell
./gradlew spotlessCheck   # Check for formatting issues
./gradlew spotlessApply   # Apply formatting fixes
```

## 📝 Commit Message Convention

The project follows
the [Conventional Commits](https://www.conventionalcommits.org/) specification
for commit messages. Each commit message should have the following format:

```
<type>(<optional scope>)<!>: <description>
```

Where:

- `type` is one of `feat`, `fix`, `docs`, `style`, `refactor`, `perf`, `test`,
  `build`, `ci`, or `chore`.
- `scope` is an optional component or module affected by the commit.
- `!` indicates a breaking change.
- `description` is a brief summary of the change.

## SonarQube

_coming soon_
