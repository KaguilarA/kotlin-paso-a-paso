// ES: Recursos y use — _resources.md
// EN: Resources and use — _resources.en.md

@file:JvmName("Lesson14")
package lessons.leccion14_resources

import java.io.StringReader
fun main() {
    // ES: use cierra el recurso aunque el bloque falle; el GC no sustituye close.
    // EN: use closes the resource even if the block fails; GC does not replace close.
    val text = StringReader("Kotlin").use { it.readText() }
    println(text)
    check(text == "Kotlin")
}
