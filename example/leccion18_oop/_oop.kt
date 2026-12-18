// ES: OOP, contratos y composición — _oop.md
// EN: OOP, contracts, and composition — _oop.en.md

@file:JvmName("Lesson18")
package lessons.leccion18_oop

interface Notifier { fun send(message: String): String }
class ConsoleNotifier : Notifier { override fun send(message: String) = "Notice: $message" }
// ES: La clase es final por defecto; private set protege cambios desde el exterior.
// EN: Classes are final by default; private set protects external changes.
class Task(val title: String) {
    var completed = false
        private set
    fun complete() { completed = true }
}
// ES: Composición: el servicio contiene un colaborador, no hereda de él.
// EN: Composition: the service holds a collaborator rather than inheriting it.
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
