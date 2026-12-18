// ES: Genéricos — _generics.md
// EN: Generics — _generics.en.md

@file:JvmName("Lesson12")
package lessons.leccion12_generics

// ES: El genérico conserva el tipo de entrada en el resultado.
// EN: The generic preserves the input type in its result.
fun <T> firstOrNull(items: List<T>): T? = items.firstOrNull()
fun main() {
    println(firstOrNull(listOf("Kotlin", "Go")))
    check(firstOrNull(emptyList<String>()) == null)
}
