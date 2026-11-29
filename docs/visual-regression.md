## Visual Regression Suite

### Overview

The framework includes visual regression testing using Playwright and a custom VisualAssert utility that compares 
screenshots against approved browser-specific baselines.

Visual testing is used to compare a current browser screenshot against an approved baseline image to detect unexpected
UI changes.

The suite performs visual validation of:
* Login Page
* Inventory Page

Visual comparisons are executed independently for:
* Chromium
* Firefox
* WebKit

Each browser maintains its own visual baselines to account for browser-specific rendering differences.

For workflow execution details, see [CI/CD Workflows](ci-cd-workflows.md).

### Baseline Structure

Visual baselines are stored separately for each browser:
```text
src/test/resources/baseline/
├── chromium/
│   ├── login.png
│   └── inventory.png
├── firefox/
│   ├── login.png
│   └── inventory.png
└── webkit/
    ├── login.png
    └── inventory.png
```
This ensures visual comparisons are performed against the correct browser-specific reference images.

### Running Visual Tests Locally

All commands below should be executed from the project root directory.

Execute the browser-specific visual suites:

#### Chromium

1. `mvn test -DsuiteXmlFile=testng-visual-chromium.xml`

#### Firefox

1. `mvn test -DsuiteXmlFile=testng-visual-firefox.xml`

#### WebKit

1. `mvn test -DsuiteXmlFile=testng-visual-webkit.xml`

Generate the Allure report:

1. `mvn allure:serve`

If the current screenshots match the approved baselines, all visual tests pass successfully.

### Refreshing Baselines

To create or update baselines, run:

Chromium

1. `mvn test -DsuiteXmlFile=testng-visual-chromium.xml -Dbaseline=true`

Firefox

1. `mvn test -DsuiteXmlFile=testng-visual-firefox.xml -Dbaseline=true`

WebKit

1. `mvn test -DsuiteXmlFile=testng-visual-webkit.xml -Dbaseline=true`

When baseline mode is enabled, the existing baseline image is replaced with the newly generated screenshot. Baseline 
mode should only be used when visual changes have been reviewed and approved.

### Visual Regression Results

During a normal visual comparison run, the framework generates:
```text
target/
├── login-<browser>-current.png
├── login-<browser>-diff.png
├── inventory-<browser>-current.png
└── inventory-<browser>-diff.png
```
**Current Image**

Represents the screenshot captured during the current test execution.

**Diff Image**

Highlights visual differences between the baseline and current image.

Differences are highlighted in red.

Diff images are generated even when no visual differences exist, providing a consistent comparison artifact. These 
artifacts can be attached to test reports and used during failure investigation.

### Visual Comparison Flow
```text
Baseline Image
↓
Current Screenshot
↓
Pixel Comparison using VisualAssert
↓
Diff Image Generated
↓
Pass / Fail Decision
```
### Failure Diagnostics

When a visual test fails, the framework automatically captures:

* Screenshot
* HTML Snapshot
* Console Logs
* Video Recording

For implementation details, see [Diagnostic Suite](diagnostic-suite.md).
