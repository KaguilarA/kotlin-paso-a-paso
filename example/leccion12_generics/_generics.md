# 12. Genéricos

[Español](_generics.md) · [English](_generics.en.md)

[Guía de ejecución](../../GUIA_EJECUCION.md)

## Qué enseña exactamente este archivo

Parámetro de tipo T y reutilización.

- El genérico conserva el tipo de entrada en el resultado.

## Paso a paso

1. Lee el [archivo fuente](_generics.kt). Identifica tipos, entradas y resultados.
2. Predice la salida antes de ejecutar.
3. Desde la raíz, ejecuta:

```sh
python tools/run.py 12
```

## Código comentado

```kotlin
@file:JvmName("Lesson12")
package lessons.leccion12_generics

// El genérico conserva el tipo de entrada en el resultado.
fun <T> firstOrNull(items: List<T>): T? = items.firstOrNull()
fun main() {
    println(firstOrNull(listOf("Kotlin", "Go")))
    check(firstOrNull(emptyList<String>()) == null)
}
```

## Practica y enseña

Explica cada declaración con tus palabras. Cambia una entrada, predice el efecto y comprueba el resultado. Añade un caso límite o una implementación alternativa y explica qué garantía ofrece el lenguaje y cuál sigue siendo responsabilidad del programa.

[README](../../README.md)
