## Load Testing Suite

### Overview

The framework includes load testing capabilities using k6.

The suite is designed to validate application responsiveness and reliability under load, by executing multiple virtual
users against mock frontend pages and API endpoints, hosted by a lightweight mock environment built with Node.js and
json-server.

For workflow execution details, see [CI/CD Workflows](ci-cd-workflows.md).

### Load Scenarios

The following load scenarios are included:

* Homepage Load
* Login Load
* Browse Load
* Order Load

Each scenario focuses on a specific user journey and can be executed independently.

### Metrics Collected

The load tests collect and aggregate the following metrics:

* Total Requests
* Total Errors
* Error Rate
* Average Latency
* P95 Latency

Results are displayed both in the GitHub Actions logs and within the generated summary artifact.

### Load Testing Architecture

The load testing suite uses k6 to generate concurrent traffic against the mock environment.

```text
k6 Virtual Users
        ↓
Mock API / Frontend
        ↓
JSON Results
        ↓
Aggregation Script
        ↓
Summary Report
```
### Performance Thresholds 

Scenarios define thresholds for:

* Response time (P95 latency) 
* Error rate 

Typical thresholds include: 

* 95% of requests completing within the configured response time budget
* Error rates remaining below the configured failure threshold 

Workflows fail automatically if thresholds are exceeded.

### Result Aggregation

The framework includes a custom aggregation script that:

* Processes raw k6 JSON output
* Calculates request totals
* Calculates error totals
* Calculates average latency
* Calculates P95 latency
* Generates a consolidated summary report

The workflow automatically fails if configured latency or error thresholds are exceeded.

### Why a Mock Environment?

The SauceDemo application requires authentication before accessing key application flows.

To isolate and independently load test specific user journeys such as browsing, login and ordering, the framework uses
a lightweight mock environment built with Node.js and json-server to host dedicated API endpoints and frontend pages.

This provides:

* Consistent test execution
* Repeatable results
* Controlled test data
* Independent load testing of individual flows
