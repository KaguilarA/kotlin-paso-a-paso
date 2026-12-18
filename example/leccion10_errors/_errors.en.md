# 10. Errors and validation

[Español](_errors.md) · [English](_errors.en.md)

[Execution guide](../../RUNNING.en.md)

## Exactly what this file teaches

toIntOrNull, require, try, and catch.

- Safe conversion: null means the integer could not be parsed.

## Step by step

1. Read the [source file](_errors.kt). Identify types, inputs, and results.
2. Predict output before running.
3. From the root, run:

```sh
python tools/run.py 10
```

## Commented code

```kotlin
@file:JvmName("Lesson10")
package lessons.leccion10_errors

fun positive(text: String): Int {
    // Safe conversion: null means the integer could not be parsed.
    val value = text.toIntOrNull() ?: error("Not an integer / No es entero")
    require(value > 0) { "Must be positive / Debe ser positivo" }
    return value
}
fun main() {
    check(positive("42") == 42)
    try { positive("-1") } catch (error: IllegalArgumentException) { println(error.message) }
}
```

## Practice and teach

Explain each declaration in your own words. Change one input, predict its effect, and check the result. Add a boundary case or another implementation and distinguish language guarantees from program responsibilities.

[README](../../README.en.md)
