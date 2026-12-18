# 14. Recursos y use

[Español](_resources.md) · [English](_resources.en.md)

[Guía de ejecución](../../GUIA_EJECUCION.md)

## Qué enseña exactamente este archivo

Closeable, use, cierre determinista y GC.

- use cierra el recurso aunque el bloque falle; el GC no sustituye close.

## Paso a paso

1. Lee el [archivo fuente](_resources.kt). Identifica tipos, entradas y resultados.
2. Predice la salida antes de ejecutar.
3. Desde la raíz, ejecuta:

```sh
python tools/run.py 14
```

## Código comentado

```kotlin
@file:JvmName("Lesson14")
package lessons.leccion14_resources

import java.io.StringReader
fun main() {
    // use cierra el recurso aunque el bloque falle; el GC no sustituye close.
    val text = StringReader("Kotlin").use { it.readText() }
    println(text)
    check(text == "Kotlin")
}
```

## Practica y enseña

Explica cada declaración con tus palabras. Cambia una entrada, predice el efecto y comprueba el resultado. Añade un caso límite o una implementación alternativa y explica qué garantía ofrece el lenguaje y cuál sigue siendo responsabilidad del programa.

[README](../../README.md)
