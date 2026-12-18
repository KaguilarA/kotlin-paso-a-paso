# 04. Conditions and loops

[Español](_control_flow.md) · [English](_control_flow.en.md)

[Execution guide](../../RUNNING.en.md)

## Exactly what this file teaches

if as an expression, for, ranges, and when.

- .. includes both endpoints; until excludes the endpoint.

## Step by step

1. Read the [source file](_control_flow.kt). Identify types, inputs, and results.
2. Predict output before running.
3. From the root, run:

```sh
python tools/run.py 4
```

## Commented code

```kotlin
@file:JvmName("Lesson4")
package lessons.leccion4_control_flow

fun main() {
    var total = 0
    // .. includes both endpoints; until excludes the endpoint.
    for (number in 1..5) total += number
    val label = if (total > 10) "large" else "small"
    val state = when (total) { 15 -> "expected"; else -> "other" }
    println("$label $state $total")
    check(total == 15)
}
```

## Practice and teach

Explain each declaration in your own words. Change one input, predict its effect, and check the result. Add a boundary case or another implementation and distinguish language guarantees from program responsibilities.

[README](../../README.en.md)
