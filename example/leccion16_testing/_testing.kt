// ES: Pruebas y check — _testing.md
// EN: Tests and check — _testing.en.md

@file:JvmName("Lesson16")
package lessons.leccion16_testing

fun validTitle(title: String): Boolean = title.isNotBlank()
fun main() {
    // ES: check lanza IllegalStateException al fallar; no depende de -ea como assert en JVM.
    // EN: check throws IllegalStateException on failure; unlike JVM assert it does not require -ea.
    for ((input, expected) in listOf("Kotlin" to true, "" to false, "   " to false)) {
        check(validTitle(input) == expected)
    }
    println("Tests passed / Pruebas correctas")
}
