# 16. Tests and check

[Español](_testing.md) · [English](_testing.en.md)

[Execution guide](../../RUNNING.en.md)

## Exactly what this file teaches

Normal cases, boundaries, and always-active check.

- check throws IllegalStateException on failure; unlike JVM assert it does not require -ea.

## Step by step

1. Read the [source file](_testing.kt). Identify types, inputs, and results.
2. Predict output before running.
3. From the root, run:

```sh
python tools/run.py 16
```

## Commented code

```kotlin
@file:JvmName("Lesson16")
package lessons.leccion16_testing

fun validTitle(title: String): Boolean = title.isNotBlank()
fun main() {
    // check throws IllegalStateException on failure; unlike JVM assert it does not require -ea.
    for ((input, expected) in listOf("Kotlin" to true, "" to false, "   " to false)) {
        check(validTitle(input) == expected)
    }
    println("Tests passed / Pruebas correctas")
}
```

## Practice and teach

Explain each declaration in your own words. Change one input, predict its effect, and check the result. Add a boundary case or another implementation and distinguish language guarantees from program responsibilities.

[README](../../README.en.md)
