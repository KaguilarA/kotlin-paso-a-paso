# 10. Errores y validación

[Español](_errors.md) · [English](_errors.en.md)

[Guía de ejecución](../../GUIA_EJECUCION.md)

## Qué enseña exactamente este archivo

toIntOrNull, require, try y catch.

- Conversión segura: null significa que no se pudo interpretar el entero.

## Paso a paso

1. Lee el [archivo fuente](_errors.kt). Identifica tipos, entradas y resultados.
2. Predice la salida antes de ejecutar.
3. Desde la raíz, ejecuta:

```sh
python tools/run.py 10
```

## Código comentado

```kotlin
@file:JvmName("Lesson10")
package lessons.leccion10_errors

fun positive(text: String): Int {
    // Conversión segura: null significa que no se pudo interpretar el entero.
    val value = text.toIntOrNull() ?: error("Not an integer / No es entero")
    require(value > 0) { "Must be positive / Debe ser positivo" }
    return value
}
fun main() {
    check(positive("42") == 42)
    try { positive("-1") } catch (error: IllegalArgumentException) { println(error.message) }
}
```

## Practica y enseña

Explica cada declaración con tus palabras. Cambia una entrada, predice el efecto y comprueba el resultado. Añade un caso límite o una implementación alternativa y explica qué garantía ofrece el lenguaje y cuál sigue siendo responsabilidad del programa.

[README](../../README.md)
