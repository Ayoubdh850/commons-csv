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

# Security and Quality Report

## 1. Tool integration

`.github/workflows/security-scan.yml` runs on every push and pull request to `master` (skipped for Dependabot) with three jobs. Tokens live only in GitHub Secrets (`GITGUARDIAN_API_KEY`, `SNYK_TOKEN`, `SONAR_TOKEN`).

- **GitGuardian (ggshield):** scans commits for leaked secrets.
- **Snyk:** `snyk test` on `webapp/pom.xml`, failing on High or above. The Dockerfile and the published image are checked from the Snyk side.
- **SonarQube Cloud:** `mvn verify` plus sonar-maven-plugin, sending JaCoCo coverage and code analysis.

CodeQL, Dependabot, Dependency Review and Scorecard complement them (see `security.md`).

## 2. Security findings and fixes

| Source | Finding | Action / result |
|---|---|---|
| GitGuardian | 0 incidents for this repository | none needed |
| Snyk `webapp/pom.xml` | Transitive jackson-databind/core 3.1.9 (2 High, 2 Medium) and commons-codec (High) | Jackson BOM pinned to 3.1.10, commons-codec to 1.23.0. **0 issues** |
| Snyk `webapp/Dockerfile` | Ubuntu JRE base: 2 High, 97 Medium, 4 Low | Moved to `eclipse-temurin:21-jre-alpine` plus `apk upgrade`. Base image alone: 7 High, 8 Medium, 15 Low |
| Snyk container scan of `ayoubdahhech/csv-analyzer:latest` | 73 OS packages and 44 Maven libraries analysed | **0 vulnerabilities** (`ok: true`) |

The 7 High findings of the Dockerfile target are Alpine packages: 6 in `sqlite-libs` and 1 in `busybox`. That target only reads the base image tag and does not see `RUN apk upgrade`. The image we actually publish contains `sqlite-libs-3.54.1-r2` and `busybox-1.37.0-r35` (checked with `docker run --rm --entrypoint apk webapp-web info -v`), which are the fixed versions, and the container scan confirms it: no vulnerability remains in the shipped image. Dependabot tracks the `FROM` line for future updates.

## 3. Code quality (SonarQube Cloud)

| Metric | Result |
|---|---|
| Quality Gate | Passed |
| Security / Reliability / Maintainability | A / A / A |
| Security Hotspots reviewed | 100% |
| Coverage | 97.1% |
| Duplications | 0.0% |
| Lines of code | 240 |

The first automatic analysis scanned the whole upstream repository (Reliability D). The CI analysis is limited to the `webapp` module, which is our code.

## 4. OpenSSF Scorecard

Code scanning shows 23 open alerts (3 High, 19 Medium, 1 Low) and 14 closed. All come from Scorecard and describe repository practices, not exploitable flaws:

- High: Code-Review, Maintained, Branch-Protection.
- Medium: Pinned-Dependencies (actions referenced by tag, not commit SHA).
- Low: CII-Best-Practices.

We fixed the Critical Dangerous-Workflow and Token-Permissions alerts earlier. The rest are accepted for now: the repository is new, and the two of us review each other's pull requests. Pinning actions by SHA and enabling branch protection are the next steps.

## 5. Lessons learned

- Secret scanning must run on every commit, because a leaked key stays in git history.
- Transitive dependencies carry risk: Jackson came in through Spring Boot, and a BOM override fixed it.
- Tools measure different things. The Dockerfile target scans the base image, the container scan checks what we ship, so findings must be triaged, not just counted.
- A smaller base image cut Medium findings from 97 to 8.
- Secrets belong in GitHub Secrets only, never in files.
