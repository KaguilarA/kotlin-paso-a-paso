# 07. Null safety

[Español](_null_safety.md) · [English](_null_safety.en.md)

[Execution guide](../../RUNNING.en.md)

## Exactly what this file teaches

Nullable types, ?., and ?: without abusing !!.

- ?. accesses only when non-null; ?: supplies a fallback.

## Step by step

1. Read the [source file](_null_safety.kt). Identify types, inputs, and results.
2. Predict output before running.
3. From the root, run:

```sh
python tools/run.py 7
```

## Commented code

```kotlin
@file:JvmName("Lesson7")
package lessons.leccion7_null_safety

fun main() {
    val name: String? = null
    // ?. accesses only when non-null; ?: supplies a fallback.
    val size = name?.length ?: 0
    println(size)
    check(size == 0)
}
```

## Practice and teach

Explain each declaration in your own words. Change one input, predict its effect, and check the result. Add a boundary case or another implementation and distinguish language guarantees from program responsibilities.

[README](../../README.en.md)
