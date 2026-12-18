// ES: Errores y validación — _errors.md
// EN: Errors and validation — _errors.en.md

@file:JvmName("Lesson10")
package lessons.leccion10_errors

fun positive(text: String): Int {
    // ES: Conversión segura: null significa que no se pudo interpretar el entero.
    // EN: Safe conversion: null means the integer could not be parsed.
    val value = text.toIntOrNull() ?: error("Not an integer / No es entero")
    require(value > 0) { "Must be positive / Debe ser positivo" }
    return value
}
fun main() {
    check(positive("42") == 42)
    try { positive("-1") } catch (error: IllegalArgumentException) { println(error.message) }
}
