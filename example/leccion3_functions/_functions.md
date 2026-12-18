# 03. Funciones

[Español](_functions.md) · [English](_functions.en.md)

[Guía de ejecución](../../GUIA_EJECUCION.md)

## Qué enseña exactamente este archivo

fun, parámetros, retorno y argumentos por defecto.

- = permite escribir una función con cuerpo de expresión.

## Paso a paso

1. Lee el [archivo fuente](_functions.kt). Identifica tipos, entradas y resultados.
2. Predice la salida antes de ejecutar.
3. Desde la raíz, ejecuta:

```sh
python tools/run.py 3
```

## Código comentado

```kotlin
@file:JvmName("Lesson3")
package lessons.leccion3_functions

// = permite escribir una función con cuerpo de expresión.
fun add(left: Int, right: Int = 1): Int = left + right
fun main() {
    println(add(2, 3))
    check(add(2) == 3)
}
```

## Practica y enseña

Explica cada declaración con tus palabras. Cambia una entrada, predice el efecto y comprueba el resultado. Añade un caso límite o una implementación alternativa y explica qué garantía ofrece el lenguaje y cuál sigue siendo responsabilidad del programa.

[README](../../README.md)
