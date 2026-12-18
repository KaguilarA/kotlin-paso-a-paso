# 02. Tipos y conversiones

[Español](_types.md) · [English](_types.en.md)

[Guía de ejecución](../../GUIA_EJECUCION.md)

## Qué enseña exactamente este archivo

Int, Double, Boolean, Char y conversión explícita.

- Los tipos numéricos no se convierten implícitamente en asignaciones.

## Paso a paso

1. Lee el [archivo fuente](_types.kt). Identifica tipos, entradas y resultados.
2. Predice la salida antes de ejecutar.
3. Desde la raíz, ejecuta:

```sh
python tools/run.py 2
```

## Código comentado

```kotlin
@file:JvmName("Lesson2")
package lessons.leccion2_types

fun main() {
    // Los tipos numéricos no se convierten implícitamente en asignaciones.
    val age: Int = 30
    val total: Double = age.toDouble() + 0.5
    val active: Boolean = true
    val initial: Char = 'K'
    println("$total $active $initial")
    check(total == 30.5)
}
```

## Practica y enseña

Explica cada declaración con tus palabras. Cambia una entrada, predice el efecto y comprueba el resultado. Añade un caso límite o una implementación alternativa y explica qué garantía ofrece el lenguaje y cuál sigue siendo responsabilidad del programa.

[README](../../README.md)
