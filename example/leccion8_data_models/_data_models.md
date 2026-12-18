# 08. Data classes

[Español](_data_models.md) · [English](_data_models.en.md)

[Guía de ejecución](../../GUIA_EJECUCION.md)

## Qué enseña exactamente este archivo

data class, propiedades, copy y estado.

- copy crea una copia superficial: objetos anidados pueden seguir compartidos.

## Paso a paso

1. Lee el [archivo fuente](_data_models.kt). Identifica tipos, entradas y resultados.
2. Predice la salida antes de ejecutar.
3. Desde la raíz, ejecuta:

```sh
python tools/run.py 8
```

## Código comentado

```kotlin
@file:JvmName("Lesson8")
package lessons.leccion8_data_models

// copy crea una copia superficial: objetos anidados pueden seguir compartidos.
data class Task(val title: String, val completed: Boolean = false)
fun main() {
    val pending = Task("Learn Kotlin")
    val done = pending.copy(completed = true)
    println(done)
    check(!pending.completed && done.completed)
}
```

## Practica y enseña

Explica cada declaración con tus palabras. Cambia una entrada, predice el efecto y comprueba el resultado. Añade un caso límite o una implementación alternativa y explica qué garantía ofrece el lenguaje y cuál sigue siendo responsabilidad del programa.

[README](../../README.md)
