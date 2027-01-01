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
# Mutation Testing - PIT

## 1. Mutation testing configuration

PIT 1.31.1 (`pitest-maven`) with `pitest-junit5-plugin` 1.2.3 is configured in `webapp/pom.xml`.

- **Target classes:** `com.example.csv_analyze.*`
- **Target tests:** the JUnit 5 tests of the same package
- **Output:** HTML report in `target/pit-reports/index.html`
- **Quality gate:** none yet (planned, see section 3)

Run it from `webapp/`:

```bash
mvn org.pitest:pitest-maven:mutationCoverage
```

PIT prints a notice that the Arcmutate Spring plugin is missing. It is only an integration hint and does not affect the result.

## 2. Mutation analysis

Latest run (1 January 2027):

| Class | Line coverage | Mutations killed |
|---|---:|---:|
| `CsvController` | 100% (34/34) | 8/8 |
| `CsvStats` | 100% (11/11) | 6/6 |
| `CsvAnalysis` | 75% (6/8) | 7/7 |
| **Total** | **96% (51/53)** | **21/21** |

- **Mutation score:** 100% (21 killed, 0 survived). Test strength is 100%.
- **Survived mutations:** none in the final run.
- **Earlier survivor:** before the `IOException` test PIT reported one mutant with no coverage, an empty-object return replacement in the error path of `CsvController`. The `IOException` test (`FailingFile`) then covered that path and killed it, moving the score from 88% (7/8) to 100%.
- **Low line coverage in `CsvAnalysis`:** the 2 lines are the private constructor of the utility class. PIT counts them, JaCoCo does not. It holds no logic and generates no mutant.

## 3. Mutation score improvement plan

1. Add `<mutationThreshold>90</mutationThreshold>` so a weaker test suite fails the PIT run.
2. Run PIT on pull requests that change `webapp/src/main`, keeping it out of the default `verify` to stay fast.
3. Try the `STRONGER` mutator group and check for new survivors.
4. When `CsvController` uses `CsvAnalysis` and `CsvStats`, add tests that assert the exact counts, so arithmetic and boundary mutants in the helpers stay killed.
