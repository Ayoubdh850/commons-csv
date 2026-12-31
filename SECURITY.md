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

# Security Analysis Report

## 1. Introduction

This document presents the security assessment performed on the Apache Commons CSV project as part of the Software Dependability course.

The main objective is to identify security vulnerabilities, detect exposed secrets, monitor dependencies, evaluate source code security and improve the security of the Docker deployment.

## 2. Security Tools

The following tools and services were integrated into the project:

| Tool | Purpose |
|---|---|
| GitHub Dependabot | Dependency vulnerability monitoring |
| GitHub Secret Scanning | Detection of exposed credentials |
| GitHub CodeQL | Static code security analysis |
| Snyk | Dependency and Docker image vulnerability analysis |
| SonarCloud | Static code analysis and security assessment |
| GitGuardian | Secret detection and repository monitoring |
| OpenSSF Scorecard | Open-source supply-chain security assessment |

## 3. GitHub Security Features

### 3.1 Dependabot

Dependabot alerts were enabled to identify vulnerable project dependencies.

Observed result:
- Open alerts: 0.

### 3.2 Secret Scanning

GitHub Secret Scanning was enabled to detect accidentally committed credentials and sensitive information.

Observed result:
- Open secret scanning alerts: 0.

### 3.3 Code Scanning

GitHub Code Scanning was enabled to collect automated security analysis results, including Scorecard findings.

The repository security configuration also includes security policies and private vulnerability reporting.

## 4. Snyk Security Analysis

Snyk was integrated to analyse Maven dependencies and the Dockerfile.

### 4.1 Maven Dependency Analysis

The latest observed results were:

| Target | Critical | High | Medium | Low |
|---|---:|---:|---:|---:|
| pom.xml | 0 | 0 | 0 | 0 |
| webapp/pom.xml | 0 | 0 | 0 | 0 |

No vulnerabilities were reported in the two Maven project targets.

### 4.2 Dockerfile Analysis

The observed Snyk results were:

| Target | Critical | High | Medium | Low |
|---|---:|---:|---:|---:|
| webapp/Dockerfile | 0 | 7 | 8 | 15 |

The Dockerfile uses the Eclipse Temurin Java 21 JRE Alpine image.

Security measures implemented in the runtime image include:

- Alpine operating system package upgrades.
- Multi-stage Docker build.
- Execution under a dedicated non-root user.
- Reduced runtime image footprint.

### 4.3 Local Docker Package Verification

The local Docker image was inspected using:

```bash
docker run --rm --entrypoint apk webapp-web info -v
```

The following installed package versions were observed:

- busybox: 1.37.0-r35
- busybox-binsh: 1.37.0-r35
- sqlite-libs: 3.54.1-r2

This confirms that the inspected local image contains these updated Alpine packages.

However, package version verification alone does not establish that all Snyk findings have been resolved.

The remaining Docker findings require individual CVE review and a new Snyk retest.

## 5. SonarCloud Security Analysis

SonarCloud was used to analyse source code security and quality.

The latest observed analysis reported:

| Metric | Result |
|---|---:|
| Security Rating | A |
| Reliability Rating | A |
| Maintainability Rating | A |
| Security Hotspots Reviewed | 100% |
| Code Coverage | 95.7% |
| Code Duplication | 0.0% |

The project successfully passed the SonarCloud Quality Gate.

## 6. GitGuardian Secret Detection

GitGuardian was connected to GitHub to monitor repositories for exposed secrets.

The repository `Ayoubdh850/commons-csv` was selected using the GitHub Repository source filter.

Observed result:
- Matching incidents: 0.

A separate incident was displayed in another repository (`sales-bigdata`), outside the scope of this project.

That incident is not attributed to Apache Commons CSV.

## 7. OpenSSF Scorecard

OpenSSF Scorecard was integrated into GitHub Actions using the Scorecard analysis workflow.

The workflow completed successfully.

GitHub Code Scanning displayed:

- Open findings: 23.
- Closed findings: 14.

Examples of detected checks include:

- Code-Review.
- Maintained.
- Branch-Protection.
- Pinned-Dependencies.

These findings identify repository security and supply-chain improvement opportunities. They should not automatically be interpreted as exploitable software vulnerabilities.

## 8. Docker Security Configuration

The Docker deployment includes several security practices:

- Multi-stage image construction.
- Alpine-based Java runtime.
- Operating system package upgrades.
- Dedicated non-root application user.
- Restricted runtime image contents.

The application is exposed on port 8080.

## 9. Conclusion

The security assessment demonstrates the integration of multiple security controls into the Apache Commons CSV project.

The Maven dependency targets reported no vulnerabilities, GitHub Dependabot and Secret Scanning reported zero open alerts, and the target repository had no matching GitGuardian incidents under the applied filter.

SonarCloud reported an A rating for Security, Reliability and Maintainability.

The Docker image still requires further Snyk vulnerability review, while the OpenSSF Scorecard findings provide opportunities to improve repository security practices.

