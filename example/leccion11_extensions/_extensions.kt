// ES: Funciones de extensión — _extensions.md
// EN: Extension functions — _extensions.en.md

@file:JvmName("Lesson11")
package lessons.leccion11_extensions

// ES: Una extensión no añade estado ni modifica la clase original.
// EN: An extension neither adds state nor modifies the original class.
fun String.wordCount(): Int = trim().split(Regex("\\s+")).count { it.isNotEmpty() }
fun main() { println("Learn Kotlin".wordCount()); check("Learn Kotlin".wordCount() == 2) }
