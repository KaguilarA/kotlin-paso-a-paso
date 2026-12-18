# 06. Texto y Unicode

[Español](_strings.md) · [English](_strings.en.md)

[Guía de ejecución](../../GUIA_EJECUCION.md)

## Qué enseña exactamente este archivo

String, plantillas, UTF-16 y bytes UTF-8.

- En JVM length cuenta unidades UTF-16, no necesariamente caracteres visuales.

## Paso a paso

1. Lee el [archivo fuente](_strings.kt). Identifica tipos, entradas y resultados.
2. Predice la salida antes de ejecutar.
3. Desde la raíz, ejecuta:

```sh
python tools/run.py 6
```

## Código comentado

```kotlin
@file:JvmName("Lesson6")
package lessons.leccion6_strings

fun main() {
    // En JVM length cuenta unidades UTF-16, no necesariamente caracteres visuales.
    val text = "café"
    val bytes = text.toByteArray(Charsets.UTF_8)
    println("${text.length} ${bytes.size}")
    check(text.length == 4 && bytes.size == 5)
}
```

## Practica y enseña

Explica cada declaración con tus palabras. Cambia una entrada, predice el efecto y comprueba el resultado. Añade un caso límite o una implementación alternativa y explica qué garantía ofrece el lenguaje y cuál sigue siendo responsabilidad del programa.

[README](../../README.md)
