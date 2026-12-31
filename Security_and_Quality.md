

<!--

&#x20;Licensed to the Apache Software Foundation (ASF) under one or more

&#x20;contributor license agreements. See the NOTICE file distributed with

&#x20;this work for additional information regarding copyright ownership.

&#x20;The ASF licenses this file to You under the Apache License, Version 2.0

&#x20;(the "License"); you may not use this file except in compliance with

&#x20;the License. You may obtain a copy of the License at



&#x20;     https://www.apache.org/licenses/LICENSE-2.0



&#x20;Unless required by applicable law or agreed to in writing, software

&#x20;distributed under the License is distributed on an "AS IS" BASIS,

&#x20;WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

&#x20;See the License for the specific language governing permissions and

&#x20;limitations under the License.

\-->



\# Security and Quality Assessment Report



\## 1. Introduction



This report presents the security and software quality assessment of the Apache Commons CSV project, developed and evaluated as part of the Software Dependability course.



The assessment focuses on automated testing, continuous integration, static code analysis, dependency security, Docker container security, and software supply-chain practices.



\## 2. CI/CD Integration



GitHub Actions was used to automate project integration, testing, and security analysis.



The repository includes the following workflows:



\- CI/CD Pipeline

\- Java CI

\- CodeQL

\- Dependabot Updates

\- Dependency Review

\- Docker Build

\- Scorecards supply-chain security



All observed workflow runs completed successfully.



\## 3. Security Assessment



\### 3.1 Dependabot



Dependabot was enabled to monitor project dependencies.



\*\*Observed result:\*\* 0 open alerts.



\### 3.2 GitHub Secret Scanning



Secret Scanning was enabled to detect accidentally exposed credentials.



\*\*Observed result:\*\* 0 open alerts.



\### 3.3 GitGuardian



GitGuardian was connected to GitHub.



The repository `Ayoubdh850/commons-csv` was selected using the repository filter.



\*\*Observed result:\*\* 0 matching incidents.



An incident detected in another repository (`sales-bigdata`) is outside the scope of this project.



\### 3.4 Snyk Analysis



Snyk was used to analyse Maven dependencies and the Dockerfile.



Latest observed results:



| Target | Critical | High | Medium | Low |

|---|---:|---:|---:|---:|

| `pom.xml` | 0 | 0 | 0 | 0 |

| `webapp/pom.xml` | 0 | 0 | 0 | 0 |

| `webapp/Dockerfile` | 0 | 7 | 8 | 15 |



The Maven dependency targets reported no vulnerabilities.



The Dockerfile target still reports operating-system-related findings that require further investigation.



\## 4. SonarCloud Quality Analysis



SonarCloud was used to evaluate code quality and maintainability.



The latest observed results were:



| Metric | Result |

|---|---:|

| Quality Gate | Passed |

| Security Rating | A |

| Reliability Rating | A |

| Maintainability Rating | A |

| Security Hotspots Reviewed | 100% |

| Code Coverage | 95.7% |

| Code Duplication | 0.0% |

| Lines of Code | 197 |



The project successfully passed the SonarCloud Quality Gate.



\## 5. Docker Container Security



The application is packaged using a multi-stage Docker build.



The runtime image is based on Eclipse Temurin Java 21 JRE Alpine.



The implemented security practices include:



\- Alpine operating system package upgrades.

\- Execution under a dedicated non-root user.

\- Reduced runtime image footprint.

\- Separation between build and runtime stages.



\### Local Package Verification



The following command was used to inspect installed Alpine packages:



```bash

docker run --rm --entrypoint apk webapp-web info -v

```



Observed package versions:



\- `busybox`: 1.37.0-r35

\- `busybox-binsh`: 1.37.0-r35

\- `sqlite-libs`: 3.54.1-r2



The local verification confirms that these package versions are present in the inspected image.



It does not independently prove that all reported Snyk vulnerabilities are resolved.



\## 6. OpenSSF Scorecard Analysis



OpenSSF Scorecard was integrated into GitHub Actions.



The Scorecard analysis workflow completed successfully.



GitHub Code Scanning displayed:



\- 23 open findings.

\- 14 closed findings.



Examples of detected checks include:



\- Code-Review

\- Maintained

\- Branch-Protection

\- Pinned-Dependencies



These findings highlight areas where repository security and software supply-chain practices can be improved.



They should be assessed individually rather than interpreted as 23 confirmed exploitable vulnerabilities.



\## 7. Testing and Code Coverage



Code coverage was analysed using SonarCloud.



The latest observed coverage was 95.7%, with 0.0% code duplication.



The testing and CI/CD workflows provide automated verification of the project build and test execution.



\## 8. Security and Quality Summary



| Component | Observed result |

|---|---|

| GitHub Actions | Successful observed runs |

| Dependabot | 0 open alerts |

| Secret Scanning | 0 open alerts |

| GitGuardian | 0 matching incidents |

| Snyk Maven targets | 0 vulnerabilities |

| Snyk Docker target | 7 High, 8 Medium, 15 Low |

| SonarCloud Quality Gate | Passed |

| SonarCloud Security | A |

| SonarCloud Reliability | A |

| SonarCloud Maintainability | A |

| SonarCloud Coverage | 95.7% |

| SonarCloud Duplications | 0.0% |

| OpenSSF Scorecard | 23 open, 14 closed findings |



\## 9. Conclusion



The Apache Commons CSV project integrates several software security and quality practices throughout its development lifecycle.



Automated CI/CD workflows, dependency monitoring, secret scanning, static code analysis, and Docker security measures contribute to improving project reliability and maintainability.



The project achieved positive SonarCloud quality ratings and reported no vulnerabilities in the analysed Maven targets.



Further work remains to investigate the Docker-related Snyk findings and address relevant OpenSSF Scorecard recommendations.



Overall, the assessment demonstrates the practical application of security and quality assurance techniques in a software development project.



