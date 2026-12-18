# 14. Resources and use

[Español](_resources.md) · [English](_resources.en.md)

[Execution guide](../../RUNNING.en.md)

## Exactly what this file teaches

Closeable, use, deterministic close, and GC.

- use closes the resource even if the block fails; GC does not replace close.

## Step by step

1. Read the [source file](_resources.kt). Identify types, inputs, and results.
2. Predict output before running.
3. From the root, run:

```sh
python tools/run.py 14
```

## Commented code

```kotlin
@file:JvmName("Lesson14")
package lessons.leccion14_resources

import java.io.StringReader
fun main() {
    // use closes the resource even if the block fails; GC does not replace close.
    val text = StringReader("Kotlin").use { it.readText() }
    println(text)
    check(text == "Kotlin")
}
```

## Practice and teach

Explain each declaration in your own words. Change one input, predict its effect, and check the result. Add a boundary case or another implementation and distinguish language guarantees from program responsibilities.

[README](../../README.en.md)
