// ES: Tipos y conversiones — _types.md
// EN: Types and conversions — _types.en.md

@file:JvmName("Lesson2")
package lessons.leccion2_types

fun main() {
    // ES: Los tipos numéricos no se convierten implícitamente en asignaciones.
    // EN: Numeric types do not implicitly convert in assignments.
    val age: Int = 30
    val total: Double = age.toDouble() + 0.5
    val active: Boolean = true
    val initial: Char = 'K'
    println("$total $active $initial")
    check(total == 30.5)
}
