# Memory, garbage collection, and cleanup

[Español](MEMORIA.md) · [English](MEMORY.en.md)

## What we want to teach

Distinguish three things: stopping use of a value, reclaiming its memory, and closing external resources. Collecting an object does not necessarily resolve an open file, connection, or subscription it represents.

## Who manages memory

This repository uses Kotlin/JVM: the JVM GC manages object memory. val prevents rebinding without changing memory management. Kotlin/Native also has its own GC; compiling Kotlin to native does not mean “no GC.”

## How to clean up correctly

Use use with Closeable/AutoCloseable and appropriate close APIs. End subscriptions, cancel work you own, and avoid retaining finished UI instances. GC does not know when a file or connection stops being useful to the application.

```kotlin
import java.io.StringReader
fun main() {
    val text = StringReader("Kotlin").use { it.readText() }
    println(text)
} // use ya cerró el reader / use has already closed the reader.
```

This fragment illustrates the idea; a function or method needs its language context and imports. See the resource lessons for complete examples.

## What can go wrong

A global collection or registered listener may keep an object alive. Do not make System.gc part of normal control flow: it replaces neither reference analysis nor resource closure. Kotlin/JVM, Native, and JS use different runtimes; do not generalize one backend’s details to all.

## Teaching exercise

Draw who retains each reference and who owns each resource. Add an alias, early return, or exception and explain what is released, when, and what may remain alive. Distinguish logical bytes, reserved capacity, and OS-reported memory: they do not always decrease together. Do not use sleeps or forced GC to demonstrate a nonexistent guarantee.

## References

[Memoria Kotlin/Native](https://kotlinlang.org/docs/native-memory-manager.html) · [use](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.io/use.html) · [JVM](https://dev.java/learn/jvm/)

[README](README.en.md)
