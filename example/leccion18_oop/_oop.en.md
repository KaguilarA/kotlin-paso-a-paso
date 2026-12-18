# 18. OOP, contracts, and composition

[Español](_oop.md) · [English](_oop.en.md)

[Execution guide](../../RUNNING.en.md)

## Exactly what this file teaches

Encapsulation, interfaces, polymorphism, and composition; replace a collaborator in a test.

- Classes are final by default; private set protects external changes.
- Composition: the service holds a collaborator rather than inheriting it.

## Step by step

1. Read the [source file](_oop.kt). Identify types, inputs, and results.
2. Predict output before running.
3. From the root, run:

```sh
python tools/run.py 18
```

The service holds a notifier rather than inheriting it: composition. Its contract lets implementations change without changing the consumer. Not every transformation needs a class; functions and simple data may suffice. Inheritance expresses a substitution relationship rather than arbitrary code sharing.

Classes are final by default; `open` allows inheritance. `private set` restricts property changes. Interfaces do not inherit state.

## Commented code

```kotlin
@file:JvmName("Lesson18")
package lessons.leccion18_oop

interface Notifier { fun send(message: String): String }
class ConsoleNotifier : Notifier { override fun send(message: String) = "Notice: $message" }
// Classes are final by default; private set protects external changes.
class Task(val title: String) {
    var completed = false
        private set
    fun complete() { completed = true }
}
// Composition: the service holds a collaborator rather than inheriting it.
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

## Practice and teach

Explain each declaration in your own words. Change one input, predict its effect, and check the result. Add a boundary case or another implementation and distinguish language guarantees from program responsibilities.

[README](../../README.en.md)
