# 12. Generics

[Español](_generics.md) · [English](_generics.en.md)

[Execution guide](../../RUNNING.en.md)

## Exactly what this file teaches

Type parameter T and reuse.

- The generic preserves the input type in its result.

## Step by step

1. Read the [source file](_generics.kt). Identify types, inputs, and results.
2. Predict output before running.
3. From the root, run:

```sh
python tools/run.py 12
```

## Commented code

```kotlin
@file:JvmName("Lesson12")
package lessons.leccion12_generics

// The generic preserves the input type in its result.
fun <T> firstOrNull(items: List<T>): T? = items.firstOrNull()
fun main() {
    println(firstOrNull(listOf("Kotlin", "Go")))
    check(firstOrNull(emptyList<String>()) == null)
}
```

## Practice and teach

Explain each declaration in your own words. Change one input, predict its effect, and check the result. Add a boundary case or another implementation and distinguish language guarantees from program responsibilities.

[README](../../README.en.md)
