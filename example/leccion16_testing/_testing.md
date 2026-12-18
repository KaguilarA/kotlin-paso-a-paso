# 16. Pruebas y check

[Español](_testing.md) · [English](_testing.en.md)

[Guía de ejecución](../../GUIA_EJECUCION.md)

## Qué enseña exactamente este archivo

Casos normales, límites y check que sigue activo.

- check lanza IllegalStateException al fallar; no depende de -ea como assert en JVM.

## Paso a paso

1. Lee el [archivo fuente](_testing.kt). Identifica tipos, entradas y resultados.
2. Predice la salida antes de ejecutar.
3. Desde la raíz, ejecuta:

```sh
python tools/run.py 16
```

## Código comentado

```kotlin
@file:JvmName("Lesson16")
package lessons.leccion16_testing

fun validTitle(title: String): Boolean = title.isNotBlank()
fun main() {
    // check lanza IllegalStateException al fallar; no depende de -ea como assert en JVM.
    for ((input, expected) in listOf("Kotlin" to true, "" to false, "   " to false)) {
        check(validTitle(input) == expected)
    }
    println("Tests passed / Pruebas correctas")
}
```

## Practica y enseña

Explica cada declaración con tus palabras. Cambia una entrada, predice el efecto y comprueba el resultado. Añade un caso límite o una implementación alternativa y explica qué garantía ofrece el lenguaje y cuál sigue siendo responsabilidad del programa.

[README](../../README.md)
