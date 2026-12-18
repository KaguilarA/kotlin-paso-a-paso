# 06. Text and Unicode

[Español](_strings.md) · [English](_strings.en.md)

[Execution guide](../../RUNNING.en.md)

## Exactly what this file teaches

String, templates, UTF-16, and UTF-8 bytes.

- On JVM length counts UTF-16 units, not necessarily visual characters.

## Step by step

1. Read the [source file](_strings.kt). Identify types, inputs, and results.
2. Predict output before running.
3. From the root, run:

```sh
python tools/run.py 6
```

## Commented code

```kotlin
@file:JvmName("Lesson6")
package lessons.leccion6_strings

fun main() {
    // On JVM length counts UTF-16 units, not necessarily visual characters.
    val text = "café"
    val bytes = text.toByteArray(Charsets.UTF_8)
    println("${text.length} ${bytes.size}")
    check(text.length == 4 && bytes.size == 5)
}
```

## Practice and teach

Explain each declaration in your own words. Change one input, predict its effect, and check the result. Add a boundary case or another implementation and distinguish language guarantees from program responsibilities.

[README](../../README.en.md)
