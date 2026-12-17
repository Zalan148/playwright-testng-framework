# Playwright TestNG Automation Framework

## Table of Contents

* Overview
* Technology Stack
* High-level Architecture
* Example Screenshot
* Prerequisites
* Configuration
* Quick Start
* Documentation Links
* Author

## Overview

A Java-based automation framework built with Playwright and TestNG demonstrating:

* UI Automation
* API Functional Testing
* Hybrid API + UI Testing
* Visual Regression Testing
* Performance Testing
* k6 Load Testing
* Docker Execution
* GitHub Actions CI/CD
* Cross-Browser Testing
* Allure Reporting

Supported browsers:

* Chromium
* Firefox
* WebKit

The framework demonstrates end-to-end automation, CI/CD integration, visual validation, performance monitoring and load 
testing using modern automation tooling.

## Technology Stack

* **Language**: Java 21
* **UI Automation**: Playwright
* **Test Framework**: TestNG
* **API Testing**: Playwright APIRequestContext
* **Reporting**: Allure
* **CI/CD**: GitHub Actions
* **Visual Testing**: Custom VisualAssert Utility
* **Performance Testing**: Browser Performance API + Playwright
* **Load Testing**: k6
* **Mock Services**: Node.js + json-server
* **Containerisation**: Docker

## High-Level Architecture

                                     GitHub Actions
                                           │

                     ┌─────────────────────┴────────────┐
                     ▼                                  ▼
                 SauceDemo                         Mock Environment
                                                (Node.js + json-server)
        ┌────────────┼─────────┐           ┌────────────┼────────────┐
        ▼                      ▼           ▼            ▼            ▼
    UI Testing         Visual Testing API Testing Hybrid Testing Load Testing

                     └─────────────────────┬────────────┘
                                           ▼
                                   Allure Reporting


## Example Screenshot

**Cross Browser Allure Overview**

Cross-browser execution results aggregated into a single Allure report for Chromium, Firefox and WebKit.


![allure-overview.jpg](images/allure-overview.jpg)


## Prerequisites

- Java 21
- Maven 3.9+
- Node.js 18+
- npm 10+
- Git
- Playwright browser binaries

### Supported Platforms

- macOS
- Windows
- Linux

Verify installation:

```bash
java -version
mvn -version
node -v
npm -v
```
## Configuration

The framework is configured to execute against the local environment by default.

Before running the framework, create the following files from the provided examples:
```text
<project-root>/.env.example
→ <project-root>/.env

<project-root>/src/test/resources/config/secrets.local.example.json
→ <project-root>/src/test/resources/config/secrets.local.json
```
Additional example configuration files are provided for dev, qa, stage and prod environments to demonstrate 
environment-specific configuration patterns.

The example files contain working default values and can be used without modification.

## Quick Start

All commands below should be executed from the project root directory.

Install dependencies:
```bash 
npm install 
mvn install -DskipTests
```

Start mock services:
```bash
npm run mock-api
```

Run Chromium suite:
```bash
mvn test -DsuiteXmlFile=testng-chromium.xml
```
Run API functional suite:
```bash
mvn test -DsuiteXmlFile=testng-api.xml
```

Generate report:
```bash
mvn allure:serve
```

## Documentation Links

Detailed documentation is available for each framework capability:

- [Functional Suite](docs/functional-suite.md)
- [API Functional Suite](docs/api-functional-suite.md)
- [Diagnostic Suite](docs/diagnostic-suite.md)
- [Hybrid Suite](docs/hybrid-suite.md)
- [Visual Regression](docs/visual-regression.md)
- [Load Testing Suite](docs/load-testing.md)
- [CI/CD](docs/ci-cd-workflows.md)
- [Docker](docs/docker-execution.md)

## Author

Created and maintained by Zalan.

This repository was developed as a personal automation engineering portfolio project demonstrating Playwright, TestNG, 
API testing, hybrid testing, visual regression testing, performance testing, load testing, Docker and GitHub Actions 
CI/CD. The framework was developed primarily on macOS.

- LinkedIn: https://www.linkedin.com/in/zalan-wadood-37098217/
- GitHub: https://github.com/Zalan148/playwright-testng-framework