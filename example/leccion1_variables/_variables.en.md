# 01. Variables and val

[Español](_variables.md) · [English](_variables.en.md)

[Execution guide](../../RUNNING.en.md)

## Exactly what this file teaches

val prevents rebinding; var permits changes.

- val does not make every object immutable; here it binds a String.
- $ inserts a value in a string template.

## Step by step

1. Read the [source file](_variables.kt). Identify types, inputs, and results.
2. Predict output before running.
3. From the root, run:

```sh
python tools/run.py 1
```

## Commented code

```kotlin
@file:JvmName("Lesson1")
package lessons.leccion1_variables

fun main() {
    // val does not make every object immutable; here it binds a String.
    val language = "Kotlin"
    var count = 1
    count += 1
    // $ inserts a value in a string template.
    println("$language count=$count")
    check(count == 2)
}
```

## Practice and teach

Explain each declaration in your own words. Change one input, predict its effect, and check the result. Add a boundary case or another implementation and distinguish language guarantees from program responsibilities.

[README](../../README.en.md)
