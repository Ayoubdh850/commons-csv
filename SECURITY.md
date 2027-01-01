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

# Security Report

## 1. Code scanning

CodeQL runs through the advanced-setup workflow `.github/workflows/codeql-analysis.yml`. It analyses the Java code with GitHub's default query suite and no custom queries, and uploads results to the Security tab. OpenSSF Scorecard (`scorecards-analysis.yml`) also publishes its findings as code scanning alerts.

## 2. Secret scanning

GitHub secret scanning and **push protection** are enabled, so a commit containing a known token is blocked before it reaches the repository. No custom patterns were needed. GitGuardian (ggshield) scans every push and pull request in `security-scan.yml`.

## 3. Dependabot

`.github/dependabot.yml` defines weekly updates for three ecosystems:

| Ecosystem | Directory | Notes |
|---|---|---|
| maven | `/webapp` | max 5 open PRs, prefix `deps:` |
| docker | `/webapp` | tracks the base image in `FROM` |
| github-actions | `/` | keeps workflow actions current |

Security updates are enabled. The manual workflow `dependabot-alerts.yml` reads the open alert count through the API with a fine-grained token (stored as `DEPENDABOT_ALERTS_TOKEN`, read-only on alerts). Its last run reported 0.

## 4. Security in CI/CD

- `ci.yml`: builds and tests the web app. JaCoCo fails the build below 70% line coverage.
- `security-scan.yml`: GitGuardian, Snyk (fails on High or above) and SonarQube Cloud.
- `dependency-review.yml`: checks dependency changes in pull requests.
- `docker-build.yml`: publishes the image only after the CI pipeline succeeds on a push.
- Workflows use least-privilege `permissions`.

## 5. Security policy

- **Priority:** Critical and High findings are fixed before merging further work. Medium and Low are planned, or documented when upstream.
- **Dependabot PRs:** merged only when all checks pass and one team member has reviewed them.
- **Secrets:** stored only in GitHub Secrets. `.env` is git-ignored and only `.env.example` is committed. An exposed token is revoked and replaced at once.
- **Reporting:** private vulnerability reporting is enabled.

## 6. Metrics

| Metric | Value |
|---|---|
| Code scanning alerts (open) | 23: 3 High, 19 Medium, 1 Low (all Scorecard) |
| Code scanning alerts (closed) | 14 |
| Secret scanning alerts | 0 |
| Dependabot alerts | 0 open |
| Snyk `pom.xml` targets | 0 issues |
| Snyk container scan of the published image | 0 vulnerabilities |

Time to remediate: the Critical Dangerous-Workflow alert, the Jackson and commons-codec findings and the Docker base image issue were each fixed within about a day of detection.
