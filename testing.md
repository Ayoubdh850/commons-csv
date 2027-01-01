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
# Unit Testing

## Approach

The web application (`webapp/`) is tested with JUnit 5 and Spring's MockMvc in standalone mode. Tests do not start a server or a database, so the whole suite runs in a few seconds (`mvn -B clean verify`, about 10 s including the build).

Mockito is on the test classpath (`spring-boot-starter-test`). The controller has no external collaborator to replace, so it is exercised directly through MockMvc with `MockMultipartFile` inputs. For the error path a small hand-written stub, `FailingFile`, throws an `IOException` when the upload is read.

## Test classes (38 tests)

| Class | Tests | Purpose |
|---|---:|---|
| `ApplicationTests` | 1 | Spring context starts |
| `CsvControllerTest` | 6 | Main upload flow and views |
| `CsvControllerEdgeCasesTest` | 19 | Edge cases and error handling |
| `CsvAnalysisTest` | 8 | Pure helpers (`countEmptyCells`, `isValidRow`) |
| `CsvStatsTest` | 4 | Row counters |

Edge cases covered: empty file, plain text that is not CSV, rows with a wrong number of columns (invalid rows are numbered as data records, starting at 1, header not counted), Unicode content, a last row without a trailing newline, and an I/O failure while reading the upload.

## FIRST principles

- **Fast:** no network, no database, MockMvc only.
- **Independent:** each test builds its own controller and input.
- **Repeatable:** no clock, randomness or shared files.
- **Self-validating:** assertions on view names, model attributes and counts.
- **Thorough:** both success and failure paths, plus boundary inputs.

## Results

Last run (1 January 2027): 38 tests, 0 failures, 0 errors, 0 skipped, `BUILD SUCCESS`. The tests run in the CI/CD pipeline on every push and pull request, and the JaCoCo gate (70% line coverage) is checked in the same build. See `coverage.md` and `mutation.md` for the quality of the suite.

Run locally:

```bash
cd webapp
mvn -B clean verify
```
