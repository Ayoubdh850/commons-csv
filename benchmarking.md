<!---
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
# Microbenchmarking with JMH

## Methods benchmarked

The benchmark class is `webapp/benchmarks/src/main/java/com/example/csv_analyze/bench/CsvParseBenchmark.java`, in a separate Maven module (`csv-benchmarks`) built with JMH 1.37.

- `parseOnly`: parses every record with Commons CSV. It is the baseline.
- `parseAndAnalyse`: parses every record and applies the application logic: count empty cells and detect rows with a wrong number of columns.

## Why these methods

Parsing and per-row analysis are the only work the application does per uploaded file, so they are the hot path. Comparing the two isolates the cost of our own logic from the cost of the library.

## Configuration

- Mode: average time, output in milliseconds per operation
- Warm-up: 3 iterations of 1 s
- Measurement: 5 iterations of 1 s
- Forks: 1
- `@Param rows`: 1,000, 10,000 and 100,000. The data set is generated in `@Setup`, not in the timed code.
- Environment: MacBook, JDK 21.0.13.1

```bash
cd webapp/benchmarks
mvn -B clean package
java -jar target/csv-benchmarks-1.0-SNAPSHOT.jar
```

## Results

| Benchmark | 1,000 rows | 10,000 rows | 100,000 rows |
|---|---:|---:|---:|
| `parseOnly` | 0.318 ms | 3.496 ms | 37.082 ms |
| `parseAndAnalyse` | 0.335 ms | 3.625 ms | 37.729 ms |

## Analysis

- **Linear scaling:** 10 times more rows cost about 11 times (1k to 10k) and 10.6 times (10k to 100k) more time. There is no super-linear effect.
- **Throughput:** about 2.7 million rows per second at 100,000 rows.
- **Cost of our analysis:** +5.3% at 1,000 rows, +3.7% at 10,000 and +1.7% at 100,000. The cost is dominated by parsing, and the overhead shrinks as the input grows.
- **Limits:** one fork on a laptop, so absolute values depend on the machine. The ranking between the two methods is the reliable result.

## Improvements

No optimisation was needed: the application code adds under 6% to the parsing time. If larger files become a concern, the next candidates are streaming rows instead of keeping all valid rows in the model. Benchmarks should be re-run after any change to the analysis logic.
