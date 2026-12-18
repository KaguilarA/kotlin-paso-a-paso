// ES: Threads y sincronización — _concurrency.md
// EN: Threads and synchronization — _concurrency.en.md

@file:JvmName("Lesson15")
package lessons.leccion15_concurrency

import java.util.concurrent.atomic.AtomicInteger
import kotlin.concurrent.thread
fun main() {
    // ES: AtomicInteger protege la actualización compartida; join espera al trabajador.
    // EN: AtomicInteger protects the shared update; join waits for the worker.
    val count = AtomicInteger(0)
    val worker = thread { repeat(100) { count.incrementAndGet() } }
    worker.join()
    println(count.get())
    check(count.get() == 100)
}
