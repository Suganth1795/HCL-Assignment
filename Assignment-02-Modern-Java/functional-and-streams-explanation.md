# One-Page Explanation: Functional Interfaces & Stream Operations (Assignments 1 & 2)

## 1. Why Functional Interfaces & Streams?
Before Java 8, processing a collection required writing explicit `for` loops, temporary mutable lists, and manual `if` checks. Functional interfaces and the Stream API let us express **what** transformation or aggregation we want declaratively, while keeping data immutable and logic easy to test.

## 2. Core Functional Interfaces Used
- **`Predicate<T>` (`boolean test(T t)`):** Evaluates a condition on each element. In `StudentAnalyticsService`, `filter(student -> student.marks() >= 50.0)` and `filter(Objects::nonNull)` use `Predicate` to retain only valid, passing students.
- **`Function<T, R>` (`R apply(T t)`):** Transforms an input `T` into an output `R`. Used in `.map(s -> String.format(...))` to convert each `Student` into a formatted report row, and in `Optional.map(...)` to extract a display string when a student is found.
- **`ToDoubleFunction<T>` (`double applyAsDouble(T t)`):** A primitive specialization of `Function` used by `.mapToDouble(Student::marks)` to avoid boxing `Double` objects during numeric aggregations (`max()`, `average()`).
- **`Consumer<T>` (`void accept(T t)`):** Performs a side-effect action on a value without returning a result. Used in `Optional.ifPresentOrElse(s -> System.out.println(...), ...)` to print a found student.

## 3. Stream Pipeline Anatomy
A Java Stream pipeline has three parts:
1. **Source:** `students.stream()` creates a sequential stream over the `List<Student>`.
2. **Intermediate Operations (Lazy):**
   - `.filter(...)` — narrows the stream without executing until a terminal operation runs.
   - `.map(...)` / `.mapToDouble(...)` — transforms elements into strings or primitive `double` values.
3. **Terminal Operations (Eager):**
   - `.count()` — returns `long` count of passing students.
   - `.max()` / `.average()` — return `OptionalDouble`, safely handling empty streams via `.orElse(0.0)`.
   - `.findFirst()` — short-circuits on the first matching student and returns `Optional<Student>`.
   - `.collect(Collectors.joining(System.lineSeparator()))` — joins formatted rows into a single report body.
   - `.toList()` (Java 16+) — produces an unmodifiable `List`.

## 4. Modern Java (15–21) Features
- **`Optional<Student>`:** Forces callers of `findById` / `findByName` to handle absent results explicitly (`orElse`, `ifPresentOrElse`) instead of risking a `NullPointerException`.
- **`switch` Expression (Java 14+):** `mapMarkToGrade` uses arrow syntax (`case 10, 9 -> "A+"`) which eliminates fall-through bugs and guarantees exhaustiveness.
- **Text Blocks (Java 15+):** `""" ... """.formatted(...)` keeps the multi-line report readable without escaped `\n` or string concatenation.
