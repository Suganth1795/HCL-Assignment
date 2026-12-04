# Debugging Report — Assignment 4

## Part 1: Logical Defect Investigation via Breakpoints & Variable Inspection (`jdb`)

### 1.1 Symptom
In [`BuggyGradeAnalyzer.java`](src/main/java/com/hcl/training/day04/BuggyGradeAnalyzer.java), `calculateAverageBuggy(new double[]{80.0, 90.0, 100.0})` returned **`56.67`** instead of the expected **`90.00`**.

### 1.2 Breakpoint & Variable Inspection (`jdb`)
Using JDK 21's `jdb` debugger (full log in [`evidence/jdb-debug-session.txt`](evidence/jdb-debug-session.txt)):
- Set breakpoints at line `13` (`sum += marks[i];`) and line `15` (`return sum / marks.length;`).
- **Hit 1 (line 13):** `i = 0`, `sum = 0.0`
- **Hit 2 (line 13):** `i = 1`, `sum = 80.0`
- **Hit 3 (line 15 — loop exited early!):** `sum = 170.0`, `marks.length = 3`

### 1.3 Root Cause & Correction
- **Root Cause:** Off-by-one loop condition `i < marks.length - 1` skipped the final element (`marks[2] = 100.0`), leaving `sum = 170.0` instead of `270.0`.
- **Correction:** Changed the loop condition in [`GradeAnalyzer.java`](src/main/java/com/hcl/training/day04/GradeAnalyzer.java) to `i < marks.length` and added null/empty/range validation.
- **Verification:** `GradeAnalyzerTest.calculateAverage_normalMarks_returnsExactAverageIncludingLastElement` passes with `90.0`.

---

## Part 2: Stack Trace Inspection (`StackTraceDemo`)

### 2.1 Captured Stack Trace ([`evidence/stack-trace-output.txt`](evidence/stack-trace-output.txt))
```text
Exception in thread "main" java.lang.NumberFormatException: For input string: "not_a_number"
	at java.base/jdk.internal.math.FloatingDecimal.readJavaFormatString(FloatingDecimal.java:2054)
	at java.base/jdk.internal.math.FloatingDecimal.parseDouble(FloatingDecimal.java:110)
	at java.base/java.lang.Double.parseDouble(Double.java:792)
	at com.hcl.training.day04.StackTraceDemo.parseStudentCsv(StackTraceDemo.java:13)
	at com.hcl.training.day04.StackTraceDemo.processRecord(StackTraceDemo.java:18)
	at com.hcl.training.day04.StackTraceDemo.main(StackTraceDemo.java:24)
```

### 2.2 Analysis
- **Exception Type:** `java.lang.NumberFormatException` (unchecked runtime exception thrown when converting a non-numeric string to a number).
- **Likely Source:** `StackTraceDemo.parseStudentCsv` at **`StackTraceDemo.java:13`** (`Double.parseDouble(parts[2].trim())`), called from `processRecord` (`line 18`) and `main` (`line 24`) with `"104, Sneha Iyer, not_a_number"`.
- **Next Debugging Step:**
  1. Inspect the raw CSV input string (`parts[2]`) at `StackTraceDemo.java:13` using a breakpoint or input logging.
  2. Wrap `Double.parseDouble` / `Integer.parseInt` in a `try-catch (NumberFormatException ex)` block (or validate with a regex/format check) and throw a clear, contextual domain exception or skip/report the malformed CSV row gracefully.
