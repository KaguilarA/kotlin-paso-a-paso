# Kotlin paso a paso

[Español](README.md) · [English](README.en.md)

Aprendiendo Kotlin en público con ayuda de la IA: pregunto, ejecuto, modifico y explico lo que voy entendiendo. Estas 18 lecciones son material para aprender y enseñar, no una afirmación de dominio.

## Qué estamos aprendiendo

Kotlin es un lenguaje de tipos estáticos y múltiples plataformas. Aquí usamos Kotlin/JVM: bytecode, interoperabilidad con Java y GC de la JVM. Null safety, data classes y funciones de orden superior ayudan a expresar el modelo; siguen haciendo falta validación y pruebas. [Documentación](https://kotlinlang.org/docs/home.html).

Las diferencias de velocidad dependen del algoritmo y la carga; los ejemplos no son benchmarks. El estilo OOP usa composición, contratos y encapsulación, no jerarquías por costumbre.

## Empezar

Requisitos: JDK 21+ y Kotlin 2.5.0 y Python 3.10+ para el ejecutor.

```sh
python tools/run.py 1
python tools/verify.py
```

[Ejecutar cada lección](GUIA_EJECUCION.md) · [Desde cero](docs/es/00_start_here.md)

| Lección | Guía |
| --- | --- |
| 1 | [Variables y val](example/leccion1_variables/_variables.md) |
| 2 | [Tipos y conversiones](example/leccion2_types/_types.md) |
| 3 | [Funciones](example/leccion3_functions/_functions.md) |
| 4 | [Condiciones y bucles](example/leccion4_control_flow/_control_flow.md) |
| 5 | [Colecciones](example/leccion5_collections/_collections.md) |
| 6 | [Texto y Unicode](example/leccion6_strings/_strings.md) |
| 7 | [Null safety](example/leccion7_null_safety/_null_safety.md) |
| 8 | [Data classes](example/leccion8_data_models/_data_models.md) |
| 9 | [Estados y sealed](example/leccion9_sealed_classes/_sealed_classes.md) |
| 10 | [Errores y validación](example/leccion10_errors/_errors.md) |
| 11 | [Funciones de extensión](example/leccion11_extensions/_extensions.md) |
| 12 | [Genéricos](example/leccion12_generics/_generics.md) |
| 13 | [Lambdas y pipelines](example/leccion13_lambdas/_lambdas.md) |
| 14 | [Recursos y use](example/leccion14_resources/_resources.md) |
| 15 | [Threads y sincronización](example/leccion15_concurrency/_concurrency.md) |
| 16 | [Pruebas y check](example/leccion16_testing/_testing.md) |
| 17 | [Áreas con menú y validación](example/leccion17_areas/_areas.md) |
| 18 | [OOP, contratos y composición](example/leccion18_oop/_oop.md) |

Las lecciones 1–16 y 18 terminan sin pedir datos. La 17 pide una opción y medidas positivas; contiene pruebas de las cuatro figuras, validación, reintentos, EOF y límites numéricos. Solo se usan bibliotecas del lenguaje/plataforma.

## Memoria y recursos

[Garbage collector y limpieza de memoria](MEMORIA.md) explica qué hace el runtime y qué debes liberar explícitamente.
