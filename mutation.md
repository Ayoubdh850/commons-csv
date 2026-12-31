<!-- Licensed to the Apache Software Foundation (ASF) under one or more contributor license agreements. See the NOTICE file distributed with this work for additional information regarding copyright ownership. The ASF licenses this file to You under the Apache License, Version 2.0 (the "License"); you may not use this file except in compliance with the License. You may obtain a copy of the License at      [https://www.apache.org/licenses/LICENSE-2.0](https://www.apache.org/licenses/LICENSE-2.0)  Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the License for the specific language governing permissions and limitations under the License. -->

# Mutation Testing - PIT

PIT evaluates the effectiveness of unit tests by introducing artificial code changes (mutations).

## Run Mutation Testing

From the WebApp directory:

```bash
mvn org.pitest:pitest-maven:mutationCoverage
```

## HTML Report

`target/pit-reports/index.html`

## Latest Results

The latest PIT mutation testing execution produced the following results:

| Metric              |       Result |
| ------------------- | -----------: |
| PIT Version         |       1.31.1 |
| Number of Classes   |            1 |
| Line Coverage       |         100% |
| Mutations Generated |           34 |
| Mutations Killed    |           34 |
| Mutation Coverage   | 100% (34/34) |
| Test Strength       |   100% (8/8) |

All 34 generated mutations were successfully detected by the test suite.

**Note:** PIT reported that the project uses Spring, but the Arcmutate Spring plugin is not installed. This is an integration notice and does not invalidate the generated report.

*Results obtained on December 31, 2026. Results may change when application code or tests are modified.*
