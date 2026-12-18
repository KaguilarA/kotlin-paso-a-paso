# 09. Estados y sealed

[Español](_sealed_classes.md) · [English](_sealed_classes.en.md)

[Guía de ejecución](../../GUIA_EJECUCION.md)

## Qué enseña exactamente este archivo

sealed interface, variantes y when exhaustivo.

- El conjunto conocido permite que when cubra todas las variantes.

## Paso a paso

1. Lee el [archivo fuente](_sealed_classes.kt). Identifica tipos, entradas y resultados.
2. Predice la salida antes de ejecutar.
3. Desde la raíz, ejecuta:

```sh
python tools/run.py 9
```

## Código comentado

```kotlin
@file:JvmName("Lesson9")
package lessons.leccion9_sealed_classes

sealed interface Status
data object Pending : Status
data class Progress(val percent: Int) : Status
// El conjunto conocido permite que when cubra todas las variantes.
fun describe(status: Status): String = when (status) {
    Pending -> "pending"
    is Progress -> "${status.percent}%"
}
fun main() { println(describe(Progress(50))); check(describe(Pending) == "pending") }
```

## Practica y enseña

Explica cada declaración con tus palabras. Cambia una entrada, predice el efecto y comprueba el resultado. Añade un caso límite o una implementación alternativa y explica qué garantía ofrece el lenguaje y cuál sigue siendo responsabilidad del programa.

[README](../../README.md)
