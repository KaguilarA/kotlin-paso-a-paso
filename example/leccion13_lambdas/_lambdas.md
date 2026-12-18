# 13. Lambdas y pipelines

[Español](_lambdas.md) · [English](_lambdas.en.md)

[Guía de ejecución](../../GUIA_EJECUCION.md)

## Qué enseña exactamente este archivo

filter, map, it y evaluación de listas.

- it nombra el único parámetro; estas operaciones de List producen colecciones intermedias.

## Paso a paso

1. Lee el [archivo fuente](_lambdas.kt). Identifica tipos, entradas y resultados.
2. Predice la salida antes de ejecutar.
3. Desde la raíz, ejecuta:

```sh
python tools/run.py 13
```

## Código comentado

```kotlin
@file:JvmName("Lesson13")
package lessons.leccion13_lambdas

fun main() {
    // it nombra el único parámetro; estas operaciones de List producen colecciones intermedias.
    val result = (1..5).filter { it % 2 == 0 }.map { it * 3 }
    println(result)
    check(result == listOf(6, 12))
}
```

## Practica y enseña

Explica cada declaración con tus palabras. Cambia una entrada, predice el efecto y comprueba el resultado. Añade un caso límite o una implementación alternativa y explica qué garantía ofrece el lenguaje y cuál sigue siendo responsabilidad del programa.

[README](../../README.md)
