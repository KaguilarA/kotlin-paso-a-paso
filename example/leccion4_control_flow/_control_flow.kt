// ES: Condiciones y bucles — _control_flow.md
// EN: Conditions and loops — _control_flow.en.md

@file:JvmName("Lesson4")
package lessons.leccion4_control_flow

fun main() {
    var total = 0
    // ES: .. incluye ambos extremos; until excluye el extremo final.
    // EN: .. includes both endpoints; until excludes the endpoint.
    for (number in 1..5) total += number
    val label = if (total > 10) "large" else "small"
    val state = when (total) { 15 -> "expected"; else -> "other" }
    println("$label $state $total")
    check(total == 15)
}
