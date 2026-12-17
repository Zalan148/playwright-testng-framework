## API Functional Testing Suite

### Overview

The API Functional Testing Suite provides standalone REST API validation using Playwright Java and TestNG.

The suite demonstrates how API requests can be used to create, retrieve and delete resources while validating HTTP 
response codes and returned data.

Unlike hybrid testing, API functional tests execute independently of browser-based UI interactions.

The suite contains nine tests across three test classes:

* UserApiTest (three tests)
* ProductApiTest (three tests)
* OrderApiTest (three tests)

The tests execute against the existing Node.js/json-server mock environment.

For workflow execution details, see [CI/CD Workflows](ci-cd-workflows.md).

### Test Coverage

**UserApiTest**

* createUserSuccessfully() - Creates a user and validates the response.
* getUserByIdSuccessfully() - Retrieves a user and validates the returned details.
* deleteUserSuccessfully() - Deletes a user and verifies that it is no longer accessible.

**ProductApiTest**

* createProductSuccessfully() - Creates a product and validates the response.
* getProductByIdSuccessfully() - Retrieves a product and validates the returned details.
* deleteProductSuccessfully() - Deletes a product and verifies that it is no longer accessible.

**OrderApiTest**

* createOrderSuccessfully() - Creates an order and validates the response.
* getOrderByIdSuccessfully() - Retrieves an order and validates the returned details.
* deleteOrderSuccessfully() - Deletes an order and verifies that it is no longer accessible.

### Mock Environment Components

**Mock API**

* Data stored in db.json
* API endpoints served by server.js
* Supports POST, GET and DELETE operations for users, products and orders

**API Functional Tests**

API functional tests perform:

1. Test data creation using API clients
2. HTTP response status validation
3. JSON response deserialisation
4. Response data validation using assertions
5. Test data cleanup

No browser interaction is required.

### Key Components

**Core Framework**

* BaseApiTest - shared API test configuration and initialisation
* BaseApiClient - base API client implementation and resource management
* ResponseValidator - HTTP response validation helpers
* JsonUtils - JSON parsing and object mapping utilities

**API Clients**

* UserClient
* ProductClient
* OrderClient

**API Test Classes**

* UserApiTest
* ProductApiTest
* OrderApiTest

**TestNG Suite**

* testng-api.xml - executes all nine API functional tests

### Test Data Management

Each API functional test creates its own test data to maintain independence between test executions.

The framework uses TestNG setup and teardown methods to manage API client initialisation and cleanup.

Test data management includes:

* Creating resources before validation
* Tracking generated resource IDs
* Deleting test-created resources during teardown
* Preventing duplicate deletion in DELETE test scenarios
* Closing API client resources after execution

This approach reduces dependencies between tests and helps maintain a consistent mock environment.

### Running the API Functional Suite Locally

All commands below should be executed from the project root directory.

Start the Mock Environment

Open a terminal and run:

`1. npm run mock-api`

Expected output:

1. Mock API + Frontend running on http://localhost:3001


The API functional tests use the mock API endpoints hosted on port 3001.

**Execute Tests**

Open a second terminal and run:

`1. mvn clean test -DsuiteXmlFile=testng-api.xml`

The suite executes all nine API functional tests sequentially.

**Generate the Allure Report**

`1. mvn allure:serve`

### Allure Reporting

The API functional suite uses the framework's existing Allure reporting integration.

Test results are organised by test class and include:

* Test execution status
* Passed and failed test results
* Test execution duration
* Test class and method information

All nine API functional tests have been verified locally through Allure reporting.

### GitHub Actions Integration

The API Functional Testing Suite is integrated into GitHub Actions through a dedicated workflow:

* api-functional.yml

The workflow performs:

1. Repository checkout
2. Java 21 and Node.js 24 configuration
3. Dependency installation
4. Mock API server startup
5. TestNG API suite execution
6. Allure results and report artifact generation

The workflow executes API tests without requiring browser installation or cross-browser execution.

The API functional workflow has been successfully executed in GitHub Actions, with all nine tests passing.

For further details, see [CI/CD Workflows](ci-cd-workflows.md).