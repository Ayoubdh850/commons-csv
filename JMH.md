<!-- Licensed to the Apache Software Foundation (ASF) under one or more

contributor license agreements. See the NOTICE file distributed with

this work for additional information regarding copyright ownership.

The ASF licenses this file to You under the Apache License, Version 2.0

(the "License"); you may not use this file except in compliance with

the License. You may obtain a copy of the License at

https://www.apache.org/licenses/LICENSE-2.0



Unless required by applicable law or agreed to in writing, software

distributed under the License is distributed on an "AS IS" BASIS,

WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

See the License for the specific language governing permissions and

limitations under the License. -->



\# JMH Microbenchmarks



This document describes the JMH benchmarks used to measure the performance of the CSV Analyzer's most demanding operations.



\## Benchmark Configuration



\- JMH version: 1.37

\- Java version: 21

\- Benchmark mode: Average time

\- Output time unit: milliseconds per operation

\- Warmup: 3 iterations, 1 second each

\- Measurement: 5 iterations, 1 second each

\- Forks: 1

\- Dataset sizes: 1,000, 10,000, and 100,000 rows



\## Benchmarked Operations



The benchmark is implemented in:



`webapp/benchmarks/src/main/java/com/example/csv\_analyze/bench/CsvParseBenchmark.java`



Two operations are measured:



\- `parseOnly`: parses CSV records without application-level analysis. This provides a baseline.

\- `parseAndAnalyse`: parses every record and applies the application's analysis logic to count empty cells and detect invalid rows.



The CSV dataset is generated during benchmark setup and contains a header and the configured number of data rows.



\## Build and Run



From the project root:



```bash

cd webapp/benchmarks

mvn clean package

java -jar target/csv-benchmarks-1.0-SNAPSHOT.jar

```



\## Latest Benchmark Results



The following measurements were obtained on a MacBook using JDK 21.0.13.1 and JMH 1.37.



| Benchmark       | 1,000 rows | 10,000 rows | 100,000 rows |

|-----------------|-----------:|------------:|-------------:|

| parseOnly       | 0.318 ms   | 3.496 ms    | 37.082 ms    |

| parseAndAnalyse | 0.335 ms   | 3.625 ms    | 37.729 ms    |



These results represent average execution time per operation. They are environment-dependent and should not be treated as universal performance guarantees.



\*Results obtained on January 1, 2027.\*

