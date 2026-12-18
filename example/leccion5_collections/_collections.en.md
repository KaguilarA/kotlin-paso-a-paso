# 05. Collections

[Español](_collections.md) · [English](_collections.en.md)

[Execution guide](../../RUNNING.en.md)

## Exactly what this file teaches

List, MutableList, Set, Map, and lookups.

- List is a read-only interface; mutableListOf allows adding elements.

## Step by step

1. Read the [source file](_collections.kt). Identify types, inputs, and results.
2. Predict output before running.
3. From the root, run:

```sh
python tools/run.py 5
```

## Commented code

```kotlin
@file:JvmName("Lesson5")
package lessons.leccion5_collections

fun main() {
    // List is a read-only interface; mutableListOf allows adding elements.
    val topics = mutableListOf("Kotlin")
    topics.add("SQL")
    val counts = mapOf("Kotlin" to 1)
    println("$topics ${counts["missing"]}")
    check(topics.size == 2)
}
```

## Practice and teach

Explain each declaration in your own words. Change one input, predict its effect, and check the result. Add a boundary case or another implementation and distinguish language guarantees from program responsibilities.

[README](../../README.en.md)
