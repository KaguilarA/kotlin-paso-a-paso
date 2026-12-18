# 13. Lambdas and pipelines

[Español](_lambdas.md) · [English](_lambdas.en.md)

[Execution guide](../../RUNNING.en.md)

## Exactly what this file teaches

filter, map, it, and list evaluation.

- it names the sole parameter; these List operations produce intermediate collections.

## Step by step

1. Read the [source file](_lambdas.kt). Identify types, inputs, and results.
2. Predict output before running.
3. From the root, run:

```sh
python tools/run.py 13
```

## Commented code

```kotlin
@file:JvmName("Lesson13")
package lessons.leccion13_lambdas

fun main() {
    // it names the sole parameter; these List operations produce intermediate collections.
    val result = (1..5).filter { it % 2 == 0 }.map { it * 3 }
    println(result)
    check(result == listOf(6, 12))
}
```

## Practice and teach

Explain each declaration in your own words. Change one input, predict its effect, and check the result. Add a boundary case or another implementation and distinguish language guarantees from program responsibilities.

[README](../../README.en.md)
