# 11. Extension functions

[Español](_extensions.md) · [English](_extensions.en.md)

[Execution guide](../../RUNNING.en.md)

## Exactly what this file teaches

Receiver extensions and static resolution.

- An extension neither adds state nor modifies the original class.

## Step by step

1. Read the [source file](_extensions.kt). Identify types, inputs, and results.
2. Predict output before running.
3. From the root, run:

```sh
python tools/run.py 11
```

## Commented code

```kotlin
@file:JvmName("Lesson11")
package lessons.leccion11_extensions

// An extension neither adds state nor modifies the original class.
fun String.wordCount(): Int = trim().split(Regex("\\s+")).count { it.isNotEmpty() }
fun main() { println("Learn Kotlin".wordCount()); check("Learn Kotlin".wordCount() == 2) }
```

## Practice and teach

Explain each declaration in your own words. Change one input, predict its effect, and check the result. Add a boundary case or another implementation and distinguish language guarantees from program responsibilities.

[README](../../README.en.md)
