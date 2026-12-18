# 15. Threads y sincronización

[Español](_concurrency.md) · [English](_concurrency.en.md)

[Guía de ejecución](../../GUIA_EJECUCION.md)

## Qué enseña exactamente este archivo

thread, join y AtomicInteger; no se usan coroutines.

- AtomicInteger protege la actualización compartida; join espera al trabajador.

## Paso a paso

1. Lee el [archivo fuente](_concurrency.kt). Identifica tipos, entradas y resultados.
2. Predice la salida antes de ejecutar.
3. Desde la raíz, ejecuta:

```sh
python tools/run.py 15
```

## Código comentado

```kotlin
@file:JvmName("Lesson15")
package lessons.leccion15_concurrency

import java.util.concurrent.atomic.AtomicInteger
import kotlin.concurrent.thread
fun main() {
    // AtomicInteger protege la actualización compartida; join espera al trabajador.
    val count = AtomicInteger(0)
    val worker = thread { repeat(100) { count.incrementAndGet() } }
    worker.join()
    println(count.get())
    check(count.get() == 100)
}
```

## Practica y enseña

Explica cada declaración con tus palabras. Cambia una entrada, predice el efecto y comprueba el resultado. Añade un caso límite o una implementación alternativa y explica qué garantía ofrece el lenguaje y cuál sigue siendo responsabilidad del programa.

[README](../../README.md)
