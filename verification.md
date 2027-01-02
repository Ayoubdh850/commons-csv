<!--
  Licensed to the Apache Software Foundation (ASF) under one or more
  contributor license agreements.  See the NOTICE file distributed with
  this work for additional information regarding copyright ownership.
  The ASF licenses this file to You under the Apache License, Version 2.0
  (the "License"); you may not use this file except in compliance with
  the License.  You may obtain a copy of the License at

      https://www.apache.org/licenses/LICENSE-2.0

  Unless required by applicable law or agreed to in writing, software
  distributed under the License is distributed on an "AS IS" BASIS,
  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  See the License for the specific language governing permissions and
  limitations under the License.
-->
# Formal Verification with JML and OpenJML

## Verification Setup

- Tool: OpenJML 21.0.30 (macOS), solver Z3 5.1.0 (bundled).
- Target: the core logic of the CSV Analyzer web app, in
  `webapp/src/main/java/com/example/csv_analyze/`:
  `CsvAnalysis.java` and `CsvStats.java`.
- OpenJML officially supports macOS, Ubuntu and WSL, not native Windows,
  so the runs were done on macOS, from the `webapp` directory.
- ESC (static): `openjml --esc --progress <CsvAnalysis.java> <CsvStats.java>`
- RAC (runtime): the sources and `jml/.../JmlDemo.java` are compiled with
  `openjml --rac` into a class directory, then run with
  `java -ea -cp <classes>:<openjml>/jmlruntime.jar ...JmlDemo`.

## Specifications Added

`CsvAnalysis`
- `countEmptyCells(String[])`: requires a non-null array with non-null
  elements; ensures `0 <= \result <= cells.length`; loop invariants and a
  decreasing clause let the prover reason about the loop.
- `isValidRow(int, int)`: requires `expectedColumns >= 0`; ensures
  `\result == (actual == expected)`.

`CsvStats`
- Constant `MAX_ROWS = 1_000_000` and class invariants on both counters
  (`0 <= count <= MAX_ROWS`).
- `recordValidRow()` / `recordInvalidRow()`: require the counter is below
  `MAX_ROWS`; ensure it grows by exactly 1 and the other counter is
  unchanged.
- `totalRows()` and the getters are pure; the total equals the sum.

## ESC Results

Static checking of the two classes, all methods, exit code 0:

| Result     | Methods |
|------------|---------|
| Valid      | 9       |
| Invalid    | 0       |
| Infeasible | 0       |
| Timeout    | 0       |
| Error      | 0       |

Both classes were proved (2 of 2) in about 1.0 second in total; each
method took under 0.3 seconds. No warnings were reported and no source
change was needed to make the proof pass (`git status` was clean).

## RAC Results

`JmlDemo` calls the methods with valid input and then with a violating one.

- Valid calls behave as expected: empty cells = 2, valid row = true,
  total rows = 2. No JML error is raised.
- `countEmptyCells(null)` violates the precondition. RAC reports
  "JML precondition is false" at the call site (`JmlDemo.java:21`) and
  points to the spec in `CsvAnalysis.java:17`. The demo then catches the
  resulting `NullPointerException`, because RAC reports the violation and
  execution continues.

## Verification Success

All 9 methods are proved against their contracts, and the runtime check
detects a deliberate contract violation. The specs are intentionally on
standalone classes that hold the core logic; the controller implements the
same logic directly, so the proof covers these classes and not the HTTP
layer. The same classes are exercised by unit tests (JUnit) and measured
by the JMH benchmarks.

## Lessons Learned

- Setup matters: `openjml` must be on the `PATH` (or called by full path),
  and commands must run from the `webapp` directory.
- RAC needs `jmlruntime.jar` on the classpath; without it the run fails
  with `NoClassDefFoundError` for `org.jmlspecs.lang.internal.bigint`.
- ESC silence is ambiguous. `--progress` and the exit code show that each
  method was really proved.
- Loop invariants are essential: without them the prover cannot bound the
  result of `countEmptyCells`.
- ESC proves the contract for all inputs; RAC only checks the executed
  runs, so the two are complementary.
- Specifying small, pure, well-isolated methods keeps proofs fast.
