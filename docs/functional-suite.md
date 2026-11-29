## Functional Testing Suite

### Overview

The Functional Testing Suite validates the core functionality of the framework across Chromium, Firefox and WebKit.

The suite includes:

* UI tests covering key end-to-end user journeys on the SauceDemo application.
* Hybrid API + UI tests that combine backend setup with frontend validation.
* API smoke tests that validate core backend functionality.
* Performance testing executed as part of the CI/CD workflow.

A mock API and frontend environment is used for hybrid testing and selected API smoke scenarios. The SauceDemo
application was chosen because it provides realistic e-commerce workflows that are well suited to UI and end-to-end
automation testing.

For further details, see:
* [Hybrid Suite](hybrid-suite.md)
* [CI/CD Workflows](ci-cd-workflows.md)

### Running the Functional Suite Locally

All commands below should be executed from the project root directory.

**Start the Mock API and Frontend**

Open a terminal and run:

1. `npm run mock-api`

Expected output:

Mock API + Frontend running on http://localhost:3001

**Execute Tests**

Open a second terminal and run one of the following:

#### Chromium

1. `mvn test -DsuiteXmlFile=testng-chromium.xml`

#### Firefox

1. `mvn test -DsuiteXmlFile=testng-firefox.xml`

#### WebKit

1. `mvn test -DsuiteXmlFile=testng-webkit.xml`

**Generate the Allure Report**

1. `mvn allure:serve`

**Failure Diagnostics**

When a test fails, the framework automatically captures:

* Screenshot
* HTML Snapshot
* Console Logs
* Video Recording

For implementation details, see [Diagnostic Suite](diagnostic-suite.md).

