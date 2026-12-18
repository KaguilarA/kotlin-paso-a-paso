// ES: Lambdas y pipelines — _lambdas.md
// EN: Lambdas and pipelines — _lambdas.en.md

@file:JvmName("Lesson13")
package lessons.leccion13_lambdas

fun main() {
    // ES: it nombra el único parámetro; estas operaciones de List producen colecciones intermedias.
    // EN: it names the sole parameter; these List operations produce intermediate collections.
    val result = (1..5).filter { it % 2 == 0 }.map { it * 3 }
    println(result)
    check(result == listOf(6, 12))
}
