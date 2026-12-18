// ES: Data classes — _data_models.md
// EN: Data classes — _data_models.en.md

@file:JvmName("Lesson8")
package lessons.leccion8_data_models

// ES: copy crea una copia superficial: objetos anidados pueden seguir compartidos.
// EN: copy is shallow: nested objects may remain shared.
data class Task(val title: String, val completed: Boolean = false)
fun main() {
    val pending = Task("Learn Kotlin")
    val done = pending.copy(completed = true)
    println(done)
    check(!pending.completed && done.completed)
}
