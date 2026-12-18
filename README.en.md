# Kotlin paso a paso

[Español](README.md) · [English](README.en.md)

Learning Kotlin in public with AI support: asking, running, modifying, and explaining what I understand. These 18 lessons are material for learning and teaching, not a claim of mastery.

## What we are learning

Kotlin is statically typed and multiplatform. Here we use Kotlin/JVM: bytecode, Java interoperability, and JVM garbage collection. Null safety, data classes, and higher-order functions express the model; validation and tests remain necessary. [Documentación](https://kotlinlang.org/docs/home.html).

Performance differences depend on algorithms and workload; examples are not benchmarks. Our OOP style uses composition, contracts, and encapsulation rather than habitual hierarchies.

## Getting started

Requirements: JDK 21+ and Kotlin 2.5.0 and Python 3.10+ for the runner.

```sh
python tools/run.py 1
python tools/verify.py
```

[Run each lesson](RUNNING.en.md) · [From zero](docs/en/00_start_here.md)

| Lesson | Guide |
| --- | --- |
| 1 | [Variables and val](example/leccion1_variables/_variables.en.md) |
| 2 | [Types and conversions](example/leccion2_types/_types.en.md) |
| 3 | [Functions](example/leccion3_functions/_functions.en.md) |
| 4 | [Conditions and loops](example/leccion4_control_flow/_control_flow.en.md) |
| 5 | [Collections](example/leccion5_collections/_collections.en.md) |
| 6 | [Text and Unicode](example/leccion6_strings/_strings.en.md) |
| 7 | [Null safety](example/leccion7_null_safety/_null_safety.en.md) |
| 8 | [Data classes](example/leccion8_data_models/_data_models.en.md) |
| 9 | [States and sealed classes](example/leccion9_sealed_classes/_sealed_classes.en.md) |
| 10 | [Errors and validation](example/leccion10_errors/_errors.en.md) |
| 11 | [Extension functions](example/leccion11_extensions/_extensions.en.md) |
| 12 | [Generics](example/leccion12_generics/_generics.en.md) |
| 13 | [Lambdas and pipelines](example/leccion13_lambdas/_lambdas.en.md) |
| 14 | [Resources and use](example/leccion14_resources/_resources.en.md) |
| 15 | [Threads and synchronization](example/leccion15_concurrency/_concurrency.en.md) |
| 16 | [Tests and check](example/leccion16_testing/_testing.en.md) |
| 17 | [Areas with a validated menu](example/leccion17_areas/_areas.en.md) |
| 18 | [OOP, contracts, and composition](example/leccion18_oop/_oop.en.md) |

Lessons 1–16 and 18 finish without input. Lesson 17 requests a shape and positive dimensions; tests cover all four shapes, validation, retries, EOF, and numeric limits. Only language/platform libraries are used.

## Memory and resources

[Garbage collection and memory cleanup](MEMORY.en.md) explains what the runtime does and what you must release explicitly.
