# 03. Functions

[Español](_functions.md) · [English](_functions.en.md)

[Execution guide](../../RUNNING.en.md)

## Exactly what this file teaches

fun, parameters, return type, and default arguments.

- = permits an expression-bodied function.

## Step by step

1. Read the [source file](_functions.kt). Identify types, inputs, and results.
2. Predict output before running.
3. From the root, run:

```sh
python tools/run.py 3
```

## Commented code

```kotlin
@file:JvmName("Lesson3")
package lessons.leccion3_functions

// = permits an expression-bodied function.
fun add(left: Int, right: Int = 1): Int = left + right
fun main() {
    println(add(2, 3))
    check(add(2) == 3)
}
```

## Practice and teach

Explain each declaration in your own words. Change one input, predict its effect, and check the result. Add a boundary case or another implementation and distinguish language guarantees from program responsibilities.

[README](../../README.en.md)
