## Diagnostic Suite

### Overview

The Diagnostic Suite contains a dedicated test that intentionally fails in order to validate the framework's
failure-handling and reporting capabilities.

The suite validates the framework's failure handling and reporting capabilities by verifying:

* Screenshot capture
* HTML snapshot capture
* Video recording
* Console log collection
* Test teardown execution
* Allure attachment generation
* Failure reporting

This suite is primarily used to confirm that diagnostic artifacts are consistently generated and attached to Allure
reports when a test fails.

For workflow execution details, see [CI/CD Workflows](ci-cd-workflows.md).

### Diagnostic Attachments

When a test failure occurs, the framework automatically captures the following diagnostic artifacts.

**Screenshot**

Captures the browser state at the point of failure.

Typical uses:

* Identifying UI defects
* Verifying page state
* Confirming element visibility issues
* Investigating locator failures

**HTML Snapshot**

Captures the complete HTML source of the page at the point of failure.

Typical uses:

* Inspecting DOM structure
* Investigating hidden elements
* Reviewing dynamic classes and attributes
* Analysing disabled or unavailable controls

Screenshots show what the user saw, while HTML snapshots help explain why the UI appeared that way.

**Video Recording**

Captures a recording of the test execution.

Typical uses:

* Investigating flaky tests
* Understanding timing issues
* Analysing animations and transitions
* Reviewing end-to-end user flows

**Console Logs**

Captures browser console output generated during test execution.

Typical uses:

* JavaScript error investigation
* Monitoring failed API requests
* Identifying frontend application issues
* Reviewing browser warnings

### Running the Diagnostic Suite Locally

All commands below should be executed from the project root directory.

**Clean Previous Results**

Remove any existing test artifacts:

**macOS / Linux**

1. `rm -rf target`

**Windows PowerShell**

1. `Remove-Item target -Recurse -Force`

**Execute the Suite**

Run the suite against one of the supported browsers:

Chromium

1. `mvn test -DsuiteXmlFile=testng-diagnostic.xml -Dbrowser=chromium`

Firefox

1. `mvn test -DsuiteXmlFile=testng-diagnostic.xml -Dbrowser=firefox`

WebKit

1. `mvn test -DsuiteXmlFile=testng-diagnostic.xml -Dbrowser=webkit`

**Generate the Allure Report**

1. `mvn allure:serve`

### Expected Result

The diagnostic test is intentionally designed to fail.

The generated Allure report should contain:

* Screenshot attachment
* HTML snapshot attachment
* Console log attachment
* Video attachment

All attachments are displayed in the **Tear Down** section of the failed test.

### Viewing the HTML Snapshot

The HTML snapshot can be opened directly using a text editor such as:

* Notepad
* Visual Studio Code
* IntelliJ IDEA

This allows inspection of the page DOM at the exact point of failure.