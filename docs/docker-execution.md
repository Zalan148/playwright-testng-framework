## Docker Execution

### Overview

The Functional Suite can be executed inside a containerised Docker environment both locally and through GitHub Actions.

Currently, Docker execution is configured to run against Chromium only.

For Docker execution through GitHub Actions, see [CI/CD Workflows](ci-cd-workflows.md).

### Running Locally

**Prerequisites**

* Docker Desktop installed and running.

**Build the Docker Image**

From the project root directory:\
`docker build --platform linux/amd64 -t playwright-tests .`

**Run the Container**

**macOS / Linux**

```bash
docker run --rm --platform linux/amd64 \
  --env-file .env \
  -p 3001:3001 \
  -v $(pwd)/reports:/app/target/surefire-reports \
  playwright-tests
```
**Windows PowerShell**
```powershell
docker run --rm --platform linux/amd64 `
  --env-file .env `
  -p 3001:3001 `
  -v ${PWD}/reports:/app/target/surefire-reports `
  playwright-tests
```

### Viewing Reports

Navigate to the reports folder and open either report:

**macOS / Linux**

1. `open reports/index.html`
2. `open reports/emailable-report.html`


**Windows PowerShell**

1. `start reports/index.html`
2. `start reports/emailable-report.html`

### Notes

* Approximately 13 Chromium tests are executed.
* The Performance Test is not executed as part of the Docker run.
* Failure attachments are not currently included in the generated Docker reports.