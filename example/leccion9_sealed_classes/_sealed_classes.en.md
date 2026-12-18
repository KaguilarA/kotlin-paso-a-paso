# 09. States and sealed classes

[Español](_sealed_classes.md) · [English](_sealed_classes.en.md)

[Execution guide](../../RUNNING.en.md)

## Exactly what this file teaches

sealed interface, variants, and exhaustive when.

- Known alternatives let when cover all variants.

## Step by step

1. Read the [source file](_sealed_classes.kt). Identify types, inputs, and results.
2. Predict output before running.
3. From the root, run:

```sh
python tools/run.py 9
```

## Commented code

```kotlin
@file:JvmName("Lesson9")
package lessons.leccion9_sealed_classes

sealed interface Status
data object Pending : Status
data class Progress(val percent: Int) : Status
// Known alternatives let when cover all variants.
fun describe(status: Status): String = when (status) {
    Pending -> "pending"
    is Progress -> "${status.percent}%"
}
fun main() { println(describe(Progress(50))); check(describe(Pending) == "pending") }
```

## Practice and teach

Explain each declaration in your own words. Change one input, predict its effect, and check the result. Add a boundary case or another implementation and distinguish language guarantees from program responsibilities.

[README](../../README.en.md)
