# 04. Condiciones y bucles

[Español](_control_flow.md) · [English](_control_flow.en.md)

[Guía de ejecución](../../GUIA_EJECUCION.md)

## Qué enseña exactamente este archivo

if como expresión, for, rangos y when.

- .. incluye ambos extremos; until excluye el extremo final.

## Paso a paso

1. Lee el [archivo fuente](_control_flow.kt). Identifica tipos, entradas y resultados.
2. Predice la salida antes de ejecutar.
3. Desde la raíz, ejecuta:

```sh
python tools/run.py 4
```

## Código comentado

```kotlin
@file:JvmName("Lesson4")
package lessons.leccion4_control_flow

fun main() {
    var total = 0
    // .. incluye ambos extremos; until excluye el extremo final.
    for (number in 1..5) total += number
    val label = if (total > 10) "large" else "small"
    val state = when (total) { 15 -> "expected"; else -> "other" }
    println("$label $state $total")
    check(total == 15)
}
```

## Practica y enseña

Explica cada declaración con tus palabras. Cambia una entrada, predice el efecto y comprueba el resultado. Añade un caso límite o una implementación alternativa y explica qué garantía ofrece el lenguaje y cuál sigue siendo responsabilidad del programa.

[README](../../README.md)
