# Memoria, garbage collector y limpieza

[Español](MEMORIA.md) · [English](MEMORY.en.md)

## Qué queremos enseñar

Distinguir tres cosas: dejar de usar un valor, recuperar su memoria y cerrar sus recursos externos. Un archivo abierto, una conexión o una suscripción no se resuelven necesariamente al recoger el objeto que los representa.

## Quién administra la memoria

Este repositorio usa Kotlin/JVM: la memoria de objetos la gestiona el GC de la JVM. val impide reasignar un enlace, no cambia el mecanismo de memoria. Kotlin/Native también dispone de un GC propio; Kotlin no significa «sin GC» por compilar a nativo.

## Cómo limpiar correctamente

Usa use con Closeable/AutoCloseable y las APIs de cierre correspondientes. Termina suscripciones, cancela trabajos que posees y evita mantener referencias a una UI que ya terminó. El GC no sabe cuándo tu archivo o conexión deja de ser útil para el negocio.

```kotlin
import java.io.StringReader
fun main() {
    val text = StringReader("Kotlin").use { it.readText() }
    println(text)
} // use ya cerró el reader / use has already closed the reader.
```

El fragmento ilustra la idea; si muestra una función o un método, debe colocarse en el contexto y con los imports del lenguaje. Consulta las lecciones de recursos para ejemplos completos.

## Qué puede salir mal

Una colección global o listener registrado puede mantener vivo un objeto. No conviertas System.gc en parte normal del flujo: no sustituye revisar referencias ni cerrar recursos. Kotlin/JVM, Native y JS tienen runtimes diferentes: no traslades detalles de un backend a todos.

## Ejercicio para enseñar

Dibuja quién conserva cada referencia y quién posee cada recurso. Agrega un alias, una salida temprana o una excepción y explica qué se libera, cuándo y qué puede seguir vivo. Distingue los bytes lógicos, la capacidad reservada y la memoria que muestra el sistema operativo: no siempre bajan al mismo tiempo. No uses sleeps ni una llamada forzada al GC para demostrar una garantía inexistente.

## Referencias

[Memoria Kotlin/Native](https://kotlinlang.org/docs/native-memory-manager.html) · [use](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.io/use.html) · [JVM](https://dev.java/learn/jvm/)

[README](README.md)
