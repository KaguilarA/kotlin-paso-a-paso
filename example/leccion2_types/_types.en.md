# 02. Types and conversions

[Español](_types.md) · [English](_types.en.md)

[Execution guide](../../RUNNING.en.md)

## Exactly what this file teaches

Int, Double, Boolean, Char, and explicit conversion.

- Numeric types do not implicitly convert in assignments.

## Step by step

1. Read the [source file](_types.kt). Identify types, inputs, and results.
2. Predict output before running.
3. From the root, run:

```sh
python tools/run.py 2
```

## Commented code

```kotlin
@file:JvmName("Lesson2")
package lessons.leccion2_types

fun main() {
    // Numeric types do not implicitly convert in assignments.
    val age: Int = 30
    val total: Double = age.toDouble() + 0.5
    val active: Boolean = true
    val initial: Char = 'K'
    println("$total $active $initial")
    check(total == 30.5)
}
```

## Practice and teach

Explain each declaration in your own words. Change one input, predict its effect, and check the result. Add a boundary case or another implementation and distinguish language guarantees from program responsibilities.

[README](../../README.en.md)
