# 08. Data classes

[Español](_data_models.md) · [English](_data_models.en.md)

[Execution guide](../../RUNNING.en.md)

## Exactly what this file teaches

data class, properties, copy, and state.

- copy is shallow: nested objects may remain shared.

## Step by step

1. Read the [source file](_data_models.kt). Identify types, inputs, and results.
2. Predict output before running.
3. From the root, run:

```sh
python tools/run.py 8
```

## Commented code

```kotlin
@file:JvmName("Lesson8")
package lessons.leccion8_data_models

// copy is shallow: nested objects may remain shared.
data class Task(val title: String, val completed: Boolean = false)
fun main() {
    val pending = Task("Learn Kotlin")
    val done = pending.copy(completed = true)
    println(done)
    check(!pending.completed && done.completed)
}
```

## Practice and teach

Explain each declaration in your own words. Change one input, predict its effect, and check the result. Add a boundary case or another implementation and distinguish language guarantees from program responsibilities.

[README](../../README.en.md)
