# Online Store API Test Automation Framework
REST Assured-based API testing framework validating Online Store endpoints with TestNG and Maven.

---

## Project Summary

| Category | Details |
|-----------|----------|
| Framework Type | REST Assured API Test Automation |
| Modules Covered | Products, Users, Cart, Login |
| Build Tool | Maven |
| Test Framework | TestNG |
| Reports | Extent Reports (implemented), Allure (optional) |
| Programming Language | Java |

---

## Overview

The Online Store API Test Automation Framework is designed to validate the RESTful APIs of a mock e-commerce application. It focuses on comprehensive testing of the **Products**, **Users**, and **Carts** modules, covering all CRUD operations, data-driven tests, sorting, filtering, authentication, and schema validation.

This framework is implemented using **REST Assured** and **TestNG**, emphasizing modularity, data-driven testing, and maintainable design through POJOs and reusable components.

---

## Features

- Complete API coverage for Products, Users, Cart, and Authentication modules.  
- CRUD, filtering, sorting, and date-range validations.  
- Strongly typed POJO model for request and response structures.  
- Data-driven testing using JSON and CSV providers.  
- JSON Schema validation for response structure verification.  
- Centralized route management and payload builders.  
- Integrated request/response logging for debugging.  
- Extent HTML reporting and optional Allure report support.  
- Parallel test execution configured through TestNG suite.

---

## Tech Stack

| Component | Technology Used |
|------------|------------------|
| Language | Java |
| API Testing | REST Assured |
| Test Framework | TestNG |
| Build Tool | Maven |
| Reporting | Extent Reports, Allure (optional) |
| Data Generation | Java Faker |
| JSON Processing | Jackson, Gson |
| Schema Validation | REST Assured JSON Schema Validator |
| Logging | Request/Response filters with file output |
| Data Providers | JSON / CSV via Jackson and BufferedReader |

---

## Project Structure

```
OnlineStore_RestAPI
│
├── src
│   ├── main
│   │   ├── java
│   │   │   ├── payloads/
│   │   │   ├── pojo/
│   │   │   ├── routes/
│   │   │   └── utils/
│   ├── test
│   │   └── java
│   │       └── testcases/
│   └── resources
│       ├── config.properties
│       ├── schema/
│       │   ├── productSchema.json
│       │   ├── userSchema.json
│       │   └── cartSchema.json
│       └── testdata/
│           ├── product.json
│           └── product.csv
│
├── logs/
│   └── test_logging.txt
│
├── reports/
│   └── Extent-Report-<timestamp>.html
│
├── pom.xml
└── testng.xml
```

---

## Framework Design

### Core Components

- **BaseClass** – Handles RestAssured setup, base URI initialization, request/response logging, and reusable validation methods.  
- **Payloads** – Contains payload builder methods for Product, User, Cart, and Login requests.  
- **POJOs** – Define structured models (`Product`, `User`, `Cart`, etc.) for serialization and deserialization.  
- **Routes** – Centralized management of all endpoint URLs.  
- **Utilities** –  
  - `ConfigReader` for property loading.  
  - `DataProviders` for JSON/CSV test data.  
  - `ExtentReporter` for HTML reporting and result logging.

---

## Test Design and Coverage

| Module | Coverage |
|---------|-----------|
| **Products** | GET all, GET by ID, sorting (asc/desc), categories, CRUD operations |
| **Users** | GET all, GET by ID, limit/sorting, create/update/delete |
| **Carts** | GET all, GET by ID, date range, user-specific, CRUD |
| **Login** | Valid and invalid authentication tests |
| **Schema** | JSON schema validation for Product, User, and Cart |

Each module follows a clear separation of logic, using reusable payloads, POJOs, and assertions powered by Hamcrest matchers.

---

## Data-Driven Testing

Data-driven functionality is implemented through the **DataProviders** utility class using:
- **JSON files** (via Jackson) for structured input.
- **CSV files** for bulk test data loading.

These data sets feed directly into TestNG tests to enable flexible, parameterized execution.

---

## Schema Validation

Response body structures are validated against JSON schemas located under:
```
/src/test/resources/schema/
```
Schemas ensure structural and data-type accuracy for key endpoints including:
- `productSchema.json`
- `userSchema.json`
- `cartSchema.json`

---

## Logging and Reports

### Request and Response Logging
All REST calls are automatically logged to:
```
/logs/test_logging.txt
```

### Reports
- **Extent Reports:** Automatically generated under `/reports/` after every execution.  
- **Allure Reports:** Supported for future integration (`io.qameta.allure` dependency already included).  
- **Sample Report:** `/reports/Extent-Report-<timestamp>.html`

---

## Test Execution

To execute the complete test suite:

**Command:**
```bash
mvn clean test
```

### TestNG Configuration
The suite file `testng.xml` defines:
- Parallel test execution (2 threads)
- All module-level test classes
- ExtentReport listener integration

---

## CI/CD Integration

This framework can be easily integrated with CI/CD tools such as **Jenkins** or **GitHub Actions** to enable scheduled or triggered regression runs.  
Configuration can include Maven build steps and artifact archiving for test reports.

---

## Future Enhancements

- Integrate Allure reporting for richer analytics.  
- Introduce environment-specific property management.  
- Implement API coverage metrics reporting.  
- Add support for dynamic data seeding using external test data sources.

---

## Author

**Dhayanithi S**  
QA Automation Tester  
Project: Online Store REST Assured API Framework
