// ES: Colecciones — _collections.md
// EN: Collections — _collections.en.md

@file:JvmName("Lesson5")
package lessons.leccion5_collections

fun main() {
    // ES: La interfaz List es de solo lectura; mutableListOf permite añadir elementos.
    // EN: List is a read-only interface; mutableListOf allows adding elements.
    val topics = mutableListOf("Kotlin")
    topics.add("SQL")
    val counts = mapOf("Kotlin" to 1)
    println("$topics ${counts["missing"]}")
    check(topics.size == 2)
}
