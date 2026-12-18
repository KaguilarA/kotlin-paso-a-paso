# 17. Áreas con menú y validación

[Español](_areas.md) · [English](_areas.en.md)

[Guía de ejecución](../../GUIA_EJECUCION.md)

## Qué enseña exactamente este archivo

Menú 1–4, números positivos finitos, reintentos, cuatro fórmulas y pruebas de sesiones.

- Una conversión válida también debe ser finita y estrictamente positiva.
- Inyectamos lectura y escritura para probar la sesión sin una terminal real.
- Los productos pueden desbordar aunque las medidas sean finitas.

## Paso a paso

1. Lee el [archivo fuente](_areas.kt). Identifica tipos, entradas y resultados.
2. Predice la salida antes de ejecutar.
3. Desde la raíz, ejecuta:

```sh
python tools/run.py 17
```

Elige 1 cuadrado, 2 triángulo, 3 círculo o 4 rectángulo. Ingresa medidas positivas en metros con punto decimal. Texto, cero, negativos y no finitos se rechazan; la pregunta se repite. El fin de entrada termina con error. Un producto fuera de rango vuelve a pedir medidas.

| Figura | Fórmula | Ejemplo | Área |
| --- | --- | --- | --- |
| Cuadrado | lado × lado | 4 | 16.00 m² |
| Triángulo | base × altura perpendicular / 2 | 6 y 3 | 9.00 m² |
| Círculo | π × radio² | 2 | 12.57 m² |
| Rectángulo | ancho × altura | 5 y 3 | 15.00 m² |

El radio no es el diámetro. Mostrar dos decimales no cambia el valor calculado; un valor positivo muy pequeño puede mostrarse como 0.00.

```sh
python tools/run.py 17 --test
```

## Código comentado

```kotlin
@file:JvmName("Lesson17")
package lessons.leccion17_areas

import java.io.BufferedReader
import java.io.Reader
import java.io.StringReader
import java.io.StringWriter
import kotlin.math.PI
import kotlin.math.abs

// Una conversión válida también debe ser finita y estrictamente positiva.
fun parsePositive(text: String): Double? = text.trim().toDoubleOrNull()?.takeIf { it.isFinite() && it > 0.0 }
fun area(choice: String, first: Double, second: Double = 0.0): Double = when (choice) {
    "1" -> first * first
    "2" -> first * second / 2.0
    "3" -> PI * first * first
    "4" -> first * second
    else -> error("Invalid shape")
}
fun readLineFrom(input: BufferedReader, output: Appendable, prompt: String): String {
    output.append(prompt)
    if (output is java.io.Flushable) output.flush()
    return input.readLine()?.trim() ?: error("Input closed / Entrada cerrada")
}
fun readPositive(input: BufferedReader, output: Appendable, prompt: String): Double {
    while (true) {
        val value = parsePositive(readLineFrom(input, output, prompt))
        if (value != null) return value
        output.append("Invalid number / Número inválido: positive and finite / positivo y finito.\n")
    }
}
// Inyectamos lectura y escritura para probar la sesión sin una terminal real.
fun run(input: BufferedReader, output: Appendable) {
    output.append("1. Cuadrado / Square\n2. Triángulo / Triangle\n3. Círculo / Circle\n4. Rectángulo / Rectangle\n")
    var choice: String
    while (true) {
        choice = readLineFrom(input, output, "Opción / Choice (1-4): ")
        if (choice in listOf("1", "2", "3", "4")) break
        output.append("Invalid choice / Opción inválida.\n")
    }
    while (true) {
        val prompt = when (choice) { "1" -> "Lado / Side"; "2" -> "Base"; "3" -> "Radio / Radius"; else -> "Ancho / Width" }
        val first = readPositive(input, output, "$prompt (m): ")
        val second = if (choice == "2" || choice == "4") readPositive(input, output, "Altura perpendicular / Perpendicular height (m): ") else 0.0
        val result = area(choice, first, second)
        // Los productos pueden desbordar aunque las medidas sean finitas.
        if (!result.isFinite() || result <= 0.0) { output.append("Area out of range / Área fuera de rango.\n"); continue }
        output.append(String.format(java.util.Locale.ROOT, "Area: %.2f m²\n", result))
        return
    }
}
fun testAreas() {
    for ((text, expected) in listOf("1\n4\n" to "16.00", "2\n6\n3\n" to "9.00", "3\n2\n" to "12.57", "4\n5\n3\n" to "15.00")) {
        val output = StringWriter(); run(StringReader(text).buffered(), output); check(expected in output.toString())
    }
    for (text in listOf("", "oops", "0", "-1", "NaN", "Infinity", "1e999", "2m", "2,5")) check(parsePositive(text) == null)
    val output = StringWriter(); run(StringReader("0\n1\nno\n0\n-1\nNaN\n4\n").buffered(), output)
    check("16.00" in output.toString())
    check(abs(area("2", 2.5, 1.5) - 1.875) < 1e-10)
    for (text in listOf("", "1\n", "2\n6\n")) check(runCatching { run(StringReader(text).buffered(), StringWriter()) }.isFailure)
    for (text in listOf("1\n1e308\n4\n", "1\n1e-300\n4\n")) {
        val buffer = StringWriter(); run(StringReader(text).buffered(), buffer); check("Area out of range" in buffer.toString())
    }
    println("Area tests passed")
}
fun main(args: Array<String>) {
    if ("--test" in args) testAreas() else run(System.`in`.bufferedReader(), System.out)
}
```

## Practica y enseña

Explica cada declaración con tus palabras. Cambia una entrada, predice el efecto y comprueba el resultado. Añade un caso límite o una implementación alternativa y explica qué garantía ofrece el lenguaje y cuál sigue siendo responsabilidad del programa.

[README](../../README.md)
