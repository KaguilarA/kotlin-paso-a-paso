# 15. Threads and synchronization

[Español](_concurrency.md) · [English](_concurrency.en.md)

[Execution guide](../../RUNNING.en.md)

## Exactly what this file teaches

thread, join, and AtomicInteger; no coroutines are used.

- AtomicInteger protects the shared update; join waits for the worker.

## Step by step

1. Read the [source file](_concurrency.kt). Identify types, inputs, and results.
2. Predict output before running.
3. From the root, run:

```sh
python tools/run.py 15
```

## Commented code

```kotlin
@file:JvmName("Lesson15")
package lessons.leccion15_concurrency

import java.util.concurrent.atomic.AtomicInteger
import kotlin.concurrent.thread
fun main() {
    // AtomicInteger protects the shared update; join waits for the worker.
    val count = AtomicInteger(0)
    val worker = thread { repeat(100) { count.incrementAndGet() } }
    worker.join()
    println(count.get())
    check(count.get() == 100)
}
```

## Practice and teach

Explain each declaration in your own words. Change one input, predict its effect, and check the result. Add a boundary case or another implementation and distinguish language guarantees from program responsibilities.

[README](../../README.en.md)
