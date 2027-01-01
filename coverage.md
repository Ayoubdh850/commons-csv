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
# Code Coverage - JaCoCo

## 1. Coverage configuration

JaCoCo 0.8.16 is configured in `webapp/pom.xml` with three executions:

- `prepare-agent` attaches the agent to the test run.
- `report` writes the HTML report to `target/site/jacoco/index.html`.
- `check` (`check-coverage`) fails the build when line coverage is below **70%** (`LINE`, `COVEREDRATIO`, minimum 0.70).

The gate runs in `mvn verify` locally and in the CI/CD pipeline, and coverage is also sent to SonarQube Cloud.

## 2. Coverage analysis

Latest run (1 January 2027, 38 tests):

| Metric | Result |
|---|---:|
| Instructions | 97% (186 of 191) |
| Branches | 100% (16 of 16) |
| Lines | 96.3% (52 of 54) |
| Methods | 12 of 13 covered |
| Classes | 4 of 4 covered |

SonarQube Cloud reports 97.1% coverage for the same code.

- **Line coverage:** 96.3%, far above the 70% gate.
- **Branch coverage:** 100%, every decision in the controller and helpers is taken both ways.
- **Lowest coverage:** all four classes of `com.example.csv_analyze` are covered. The package total is the lowest figure, at 97% of instructions.
- **Methods not covered:** only `Application.main`. It contains the single `SpringApplication.run` call and the closing line, which explains the 2 missed lines and 5 missed instructions. `ApplicationTests` starts the context through the test runner, not through `main`.

## 3. Coverage improvement plan

1. Keep the 70% gate and add a branch gate (for example 90%), since branches are already at 100%.
2. Add a test that calls `Application.main` with `--server.port=0` only if it can run without side effects. Otherwise document it as accepted, because it holds no logic.
3. The controller does not call the specified helpers `CsvAnalysis` and `CsvStats` yet. When it does, keep their tests and re-check coverage.
4. Review the JaCoCo report after every new feature and add tests for each new branch before merging.
