# ai-sdlc-platform

A minimal Kotlin/JVM app built with Gradle (Kotlin DSL). It contains a small `Calculator`
(add, subtract, multiply, divide) with JUnit 5 unit tests. Divide by zero throws
`ArithmeticException`.

Requires JDK 17 and a system-installed Gradle. The project does not include a Gradle wrapper.

## Commands

```sh
gradle build   # compile and run checks
gradle test    # run the JUnit 5 tests
gradle run     # run the example entry point (com.alpha.app.MainKt)
```
