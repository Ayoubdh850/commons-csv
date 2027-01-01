\<!-- Licensed to the Apache Software Foundation (ASF) under one or more contributor license agreements. See the NOTICE file distributed with this work for additional information regarding copyright ownership. The ASF licenses this file to You under the Apache License, Version 2.0 (the "License"); you may not use this file except in compliance with the License. You may obtain a copy of the License at [https://www.apache.org/licenses/LICENSE-2.0](https://www.apache.org/licenses/LICENSE-2.0)  Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the License for the specific language governing permissions and limitations under the License. -->

# Code Coverage - JaCoCo

JaCoCo measures the code coverage of the WebApp tests.

## Minimum Coverage

The minimum required line coverage is 70%.

## Run Coverage Verification

From the project root, run:

```bash
cd webapp
mvn clean verify
```

## HTML Report

The generated HTML report is available at:

`target/site/jacoco/index.html`

## Latest Results

The latest JaCoCo execution produced the following results:

| Metric               |        Result |
| -------------------- | ------------: |
| JaCoCo Version       |        0.8.16 |
| Instruction Coverage | 97% (186/191) |
| Branch Coverage      |  100% (16/16) |
| Line Coverage        | 96.3% (52/54) |
| Missed Instructions  |       5 / 191 |
| Missed Branches      |        0 / 16 |
| Classes Analyzed     |             4 |

All configured JaCoCo coverage checks were successfully met. The project exceeded the required minimum line coverage of 70%.

*Results obtained on January 1, 2027. Results may change when application code or tests are modified.*
