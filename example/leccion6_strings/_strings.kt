// ES: Texto y Unicode — _strings.md
// EN: Text and Unicode — _strings.en.md

@file:JvmName("Lesson6")
package lessons.leccion6_strings

fun main() {
    // ES: En JVM length cuenta unidades UTF-16, no necesariamente caracteres visuales.
    // EN: On JVM length counts UTF-16 units, not necessarily visual characters.
    val text = "café"
    val bytes = text.toByteArray(Charsets.UTF_8)
    println("${text.length} ${bytes.size}")
    check(text.length == 4 && bytes.size == 5)
}
