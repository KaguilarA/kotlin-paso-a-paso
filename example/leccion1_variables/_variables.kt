// ES: Variables y val — _variables.md
// EN: Variables and val — _variables.en.md

@file:JvmName("Lesson1")
package lessons.leccion1_variables

fun main() {
    // ES: val no vuelve inmutable todo objeto; aquí enlaza un String.
    // EN: val does not make every object immutable; here it binds a String.
    val language = "Kotlin"
    var count = 1
    count += 1
    // ES: $ inserta un valor en una plantilla de texto.
    // EN: $ inserts a value in a string template.
    println("$language count=$count")
    check(count == 2)
}
