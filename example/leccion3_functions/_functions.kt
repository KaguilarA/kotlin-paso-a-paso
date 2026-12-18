// ES: Funciones — _functions.md
// EN: Functions — _functions.en.md

@file:JvmName("Lesson3")
package lessons.leccion3_functions

// ES: = permite escribir una función con cuerpo de expresión.
// EN: = permits an expression-bodied function.
fun add(left: Int, right: Int = 1): Int = left + right
fun main() {
    println(add(2, 3))
    check(add(2) == 3)
}
