// ES: Null safety — _null_safety.md
// EN: Null safety — _null_safety.en.md

@file:JvmName("Lesson7")
package lessons.leccion7_null_safety

fun main() {
    val name: String? = null
    // ES: ?. accede solo si no es null; ?: define un valor alternativo.
    // EN: ?. accesses only when non-null; ?: supplies a fallback.
    val size = name?.length ?: 0
    println(size)
    check(size == 0)
}
