# 07. Null safety

[Español](_null_safety.md) · [English](_null_safety.en.md)

[Guía de ejecución](../../GUIA_EJECUCION.md)

## Qué enseña exactamente este archivo

Tipos ?, ?. y ?: sin abusar de !!.

- ?. accede solo si no es null; ?: define un valor alternativo.

## Paso a paso

1. Lee el [archivo fuente](_null_safety.kt). Identifica tipos, entradas y resultados.
2. Predice la salida antes de ejecutar.
3. Desde la raíz, ejecuta:

```sh
python tools/run.py 7
```

## Código comentado

```kotlin
@file:JvmName("Lesson7")
package lessons.leccion7_null_safety

fun main() {
    val name: String? = null
    // ?. accede solo si no es null; ?: define un valor alternativo.
    val size = name?.length ?: 0
    println(size)
    check(size == 0)
}
```

## Practica y enseña

Explica cada declaración con tus palabras. Cambia una entrada, predice el efecto y comprueba el resultado. Añade un caso límite o una implementación alternativa y explica qué garantía ofrece el lenguaje y cuál sigue siendo responsabilidad del programa.

[README](../../README.md)
