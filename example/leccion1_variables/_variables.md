# 01. Variables y val

[Español](_variables.md) · [English](_variables.en.md)

[Guía de ejecución](../../GUIA_EJECUCION.md)

## Qué enseña exactamente este archivo

val impide reasignar el enlace; var permite cambiarlo.

- val no vuelve inmutable todo objeto; aquí enlaza un String.
- $ inserta un valor en una plantilla de texto.

## Paso a paso

1. Lee el [archivo fuente](_variables.kt). Identifica tipos, entradas y resultados.
2. Predice la salida antes de ejecutar.
3. Desde la raíz, ejecuta:

```sh
python tools/run.py 1
```

## Código comentado

```kotlin
@file:JvmName("Lesson1")
package lessons.leccion1_variables

fun main() {
    // val no vuelve inmutable todo objeto; aquí enlaza un String.
    val language = "Kotlin"
    var count = 1
    count += 1
    // $ inserta un valor en una plantilla de texto.
    println("$language count=$count")
    check(count == 2)
}
```

## Practica y enseña

Explica cada declaración con tus palabras. Cambia una entrada, predice el efecto y comprueba el resultado. Añade un caso límite o una implementación alternativa y explica qué garantía ofrece el lenguaje y cuál sigue siendo responsabilidad del programa.

[README](../../README.md)
