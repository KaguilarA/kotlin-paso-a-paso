# 05. Colecciones

[Español](_collections.md) · [English](_collections.en.md)

[Guía de ejecución](../../GUIA_EJECUCION.md)

## Qué enseña exactamente este archivo

List, MutableList, Set, Map y búsquedas.

- La interfaz List es de solo lectura; mutableListOf permite añadir elementos.

## Paso a paso

1. Lee el [archivo fuente](_collections.kt). Identifica tipos, entradas y resultados.
2. Predice la salida antes de ejecutar.
3. Desde la raíz, ejecuta:

```sh
python tools/run.py 5
```

## Código comentado

```kotlin
@file:JvmName("Lesson5")
package lessons.leccion5_collections

fun main() {
    // La interfaz List es de solo lectura; mutableListOf permite añadir elementos.
    val topics = mutableListOf("Kotlin")
    topics.add("SQL")
    val counts = mapOf("Kotlin" to 1)
    println("$topics ${counts["missing"]}")
    check(topics.size == 2)
}
```

## Practica y enseña

Explica cada declaración con tus palabras. Cambia una entrada, predice el efecto y comprueba el resultado. Añade un caso límite o una implementación alternativa y explica qué garantía ofrece el lenguaje y cuál sigue siendo responsabilidad del programa.

[README](../../README.md)
