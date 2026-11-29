## Hybrid Testing Suite

### Overview

The Hybrid Testing Suite combines API interactions with UI verification using Playwright and TestNG.

The suite demonstrates how API calls can be used to create or prepare test data before validating the resulting
behaviour through the user interface. This approach reduces UI execution time while maintaining end-to-end validation.

The suite currently contains five hybrid test classes, including the multi-stage ApiUiFlowTest:

* ApiUiFlowTest (contains two tests)
* HybridLoginBypassTest
* HybridOrderFlowTest
* HybridProductFlowTest
* HybridUserFlowTest

A mock API and frontend environment are used because SauceDemo does not support several capabilities required for hybrid
testing, including:

* API-driven creation of users, products and orders
* Token injection into localStorage
* Custom data setup required for hybrid scenarios

To support these flows, a mock environment was implemented.

For workflow execution details, see [CI/CD Workflows](ci-cd-workflows.md).

### Mock Environment Components

**Mock API**

* Data stored in db.json
* API endpoints served by server.js

**Mock Frontend**

Static mock frontend pages served from the public directory, including:

* index.html
* login.html
* products.html
* orders.html
* cart.html

**Hybrid Tests**

Hybrid tests combine:

1. API setup using custom API clients
2. Data injection using browser storage
3. UI navigation using Playwright
4. UI verification using assertions

**Browser LocalStorage**

Hybrid tests use browser localStorage to bridge API-created data and frontend validation workflows.

### Key Components

**Core Framework**

* BaseTest - shared Playwright and TestNG setup
* BaseApiClient - base API client implementation
* ResponseValidator - API response validation helpers
* JsonUtils - JSON parsing and object mapping utilities

**API Clients**

* AuthClient
* OrderClient
* ProductClient
* UserClient

**Hybrid Test Classes**

* ApiUiFlowTest
* HybridLoginBypassTest
* HybridOrderFlowTest
* HybridProductFlowTest
* HybridUserFlowTest

### Running the Hybrid Suite Locally

All commands below should be executed from the project root directory.

**Start the Mock Environment**

Open a terminal and run:

1. `npm run mock-api`

Expected output:

1. Mock API + Frontend running on http://localhost:3001

This starts:

* Mock API endpoints on:

http://localhost:3001

* Mock frontend pages on:

http://localhost:3001

**Execute Tests**

Open a second terminal and run one of the following suites:

#### Chromium

1. `mvn test -DsuiteXmlFile=testng-chromium-hybrid.xml`

#### Firefox

1. `mvn test -DsuiteXmlFile=testng-firefox-hybrid.xml`

#### WebKit

1. `mvn test -DsuiteXmlFile=testng-webkit-hybrid.xml`

**Generate the Allure Report**

1. `mvn allure:serve`

### ApiUiFlowTest Reporting

The ApiUiFlowTest demonstrates enhanced reporting capabilities and includes:

* API-created order ID
* UI screenshot
* JVM memory usage
* Browser performance timing data
* Performance timing JSON attachment

These artifacts are displayed directly within the Allure report.

### Failure Diagnostics

When a hybrid test fails, the framework automatically captures:

* Screenshot
* HTML Snapshot
* Console Logs
* Video Recording

For implementation details, see [Diagnostic Suite](diagnostic-suite.md).
