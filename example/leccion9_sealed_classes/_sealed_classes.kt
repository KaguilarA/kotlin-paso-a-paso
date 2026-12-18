// ES: Estados y sealed — _sealed_classes.md
// EN: States and sealed classes — _sealed_classes.en.md

@file:JvmName("Lesson9")
package lessons.leccion9_sealed_classes

sealed interface Status
data object Pending : Status
data class Progress(val percent: Int) : Status
// ES: El conjunto conocido permite que when cubra todas las variantes.
// EN: Known alternatives let when cover all variants.
fun describe(status: Status): String = when (status) {
    Pending -> "pending"
    is Progress -> "${status.percent}%"
}
fun main() { println(describe(Progress(50))); check(describe(Pending) == "pending") }
