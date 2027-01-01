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
# Docker Report

## Files

- `webapp/Dockerfile`: builds the CSV Analyzer web app (Spring Boot, Java 21).
- `webapp/docker-compose.yml`: runs the web app together with PostgreSQL.
- `.github/workflows/docker-build.yml`: builds and pushes the image to DockerHub.

## Dockerfile

Multi-stage build.

1. **Build stage:** `maven:3.9-eclipse-temurin-21`. Dependencies are downloaded in their own layer (`dependency:go-offline`), then the source is copied and packaged with `-DskipTests`.
2. **Runtime stage:** `eclipse-temurin:21-jre-alpine`. It holds only the JRE and the JAR. `apk upgrade --no-cache` installs the latest Alpine security fixes, and the app runs as a non-root user (`appuser`, created with `addgroup -S` and `adduser -S`).

The Alpine base cut the Snyk findings of the Dockerfile target from 97 Medium to 8 Medium. The published image has 0 known vulnerabilities in the Snyk container scan (see `SECURITY.md`).

## docker-compose.yml

- `web`: the app on port 8080, `restart: on-failure`. The healthcheck uses `wget` on `127.0.0.1:8080`, because Alpine has no `bash`.
- `db`: `postgres:16` with the named volume `db_data`, a `pg_isready` healthcheck and `restart: on-failure`.
- `web` starts only when `db` is healthy (`depends_on` with `service_healthy`).
- Database credentials come from a `.env` file that is not committed. The repository contains `.env.example` with dummy values.

Both services report `healthy` in `docker compose ps`.

## Anti-patterns avoided

- No `:latest` base images: tags are fixed.
- No secrets in the Dockerfile or the compose file.
- `COPY` instead of `ADD`.
- Not running as root.
- Build tools are not shipped in the final image.
- `.dockerignore` keeps `target/`, IDE files and `.git` out of the build context.

## Audit of the reference workflow

1. **Trigger:** `workflow_run` on the CI/CD workflow with `conclusion == 'success'`, so it runs only after a successful pipeline.
2. **Secrets:** the DockerHub username and token are GitHub secrets.
3. **Multi-platform:** `linux/amd64` and `linux/arm64`.
4. **Caching:** `cache-from` and `cache-to` with `type=gha`.
5. **Metadata:** `docker/metadata-action` creates the tags `latest` and `sha-<commit>`.

## DockerHub image

```bash
docker pull ayoubdahhech/csv-analyzer:latest
```
