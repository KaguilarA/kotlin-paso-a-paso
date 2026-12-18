# 18. OOP, contratos y composición

[Español](_oop.md) · [English](_oop.en.md)

[Guía de ejecución](../../GUIA_EJECUCION.md)

## Qué enseña exactamente este archivo

Encapsulación, interfaz, polimorfismo y composición; sustituir un colaborador en una prueba.

- La clase es final por defecto; private set protege cambios desde el exterior.
- Composición: el servicio contiene un colaborador, no hereda de él.

## Paso a paso

1. Lee el [archivo fuente](_oop.kt). Identifica tipos, entradas y resultados.
2. Predice la salida antes de ejecutar.
3. Desde la raíz, ejecuta:

```sh
python tools/run.py 18
```

El servicio tiene un notifier en lugar de heredar de él: composición. El contrato permite cambiar la implementación sin cambiar al consumidor. Una clase no es necesaria para toda transformación; funciones y datos simples pueden bastar. La herencia expresa una relación de sustitución, no es una herramienta para compartir cualquier fragmento de código.

Las clases son finales por defecto; `open` permite herencia. `private set` restringe cambios de una propiedad. Las interfaces no heredan estado.

## Código comentado

```kotlin
@file:JvmName("Lesson18")
package lessons.leccion18_oop

interface Notifier { fun send(message: String): String }
class ConsoleNotifier : Notifier { override fun send(message: String) = "Notice: $message" }
// La clase es final por defecto; private set protege cambios desde el exterior.
class Task(val title: String) {
    var completed = false
        private set
    fun complete() { completed = true }
}
// Composición: el servicio contiene un colaborador, no hereda de él.
class TaskService(private val notifier: Notifier) {
    fun complete(task: Task): String { task.complete(); return notifier.send(task.title) }
}
fun main() {
    val task = Task("Learn OOP")
    println(TaskService(ConsoleNotifier()).complete(task))
    check(task.completed)
    val fake = object : Notifier { override fun send(message: String) = "fake:$message" }
    check(TaskService(fake).complete(Task("Kotlin")) == "fake:Kotlin")
}
```

## Practica y enseña

Explica cada declaración con tus palabras. Cambia una entrada, predice el efecto y comprueba el resultado. Añade un caso límite o una implementación alternativa y explica qué garantía ofrece el lenguaje y cuál sigue siendo responsabilidad del programa.

[README](../../README.md)
