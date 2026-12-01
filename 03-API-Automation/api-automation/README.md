# E-Commerce API Automation

API test automation for the public [Automation Exercise](https://automationexercise.com/api_list) REST API, written in Java with REST Assured, TestNG and Maven. The tests run on every push through GitHub Actions.

## Tech stack

- Java 21
- REST Assured 5.5
- TestNG 7.11
- Maven
- ExtentReports 5 (HTML report)
- GitHub Actions (CI)

## Project structure

```text
.
├── pom.xml
├── testng.xml
├── .github/workflows/api-tests.yml    Runs the suite on push and pull request
├── docs
│   └── Test_Documentation.xlsx        Summary, test cases and bug log
├── postman
│   └── E-Commerce_API.postman_collection.json
├── reports                            Generated Extent report (git-ignored)
└── src
    ├── main/java
    │   ├── apiConfig/BaseApi          Base URL and the shared request setup
    │   ├── endpoints/Routes           Endpoint paths in one place
    │   ├── clients                    One client class per API area
    │   └── payloads/PayloadData       Request data for account creation
    └── test/java
        ├── tests                      Test classes (assertions only)
        └── utils                      Extent report manager and TestNG listener
```

## How it is organised

- **Client classes.** `ProductsClient`, `AuthClient` and `AccountClient` build and send the requests. The tests only call them and check the response, the same idea as page objects in UI automation.
- **BaseApi.** Holds the base URL and the common request settings. The URL can be changed from the command line with `-DbaseUrl=...`.
- **Routes.** All endpoint paths are constants in one class.
- **PayloadData.** Builds the account form and a unique email for every run, so the account test can be repeated. The test deletes the account at the end.
- **Response checks.** Assertions read the JSON fields with JsonPath instead of searching the raw text.

## What is tested

| Test class | Test | Endpoint |
|---|---|---|
| `ProductsApiTests` | Products list | `GET /api/productsList` |
| | Search with a keyword | `POST /api/searchProduct` |
| | Search with an empty term | `POST /api/searchProduct` |
| | Brands list | `GET /api/brandsList` |
| `AuthenticationApiTests` | Invalid credentials | `POST /api/verifyLogin` |
| | Missing email | `POST /api/verifyLogin` |
| | Missing password | `POST /api/verifyLogin` |
| `AccountApiTests` | Create an account (then delete it) | `POST /api/createAccount`, `DELETE /api/deleteAccount` |

## Running the tests

Requirements: JDK 21 and Maven.

```bash
mvn clean test
```

The report is written to `reports/ExtentReport.html`. In GitHub Actions it is uploaded as the `extent-report` artifact.

## Test documentation

`docs/Test_Documentation.xlsx` has three sheets:

- **Summary**: totals and a per-module table, calculated with formulas.
- **Test_Cases**: 12 test cases with the automated test that covers each one, status and comments. Cases without an automated test yet are marked Not Executed.
- **Bug_Log**: 3 findings about the API behaviour.

The statuses come from the last recorded run (2026-08-11). The tests were refactored after that run, so run the suite again and update the Status column.

## Findings about the API

- `POST /api/verifyLogin` answers with HTTP 200 even when the login is invalid or parameters are missing; the real status is only inside the JSON `responseCode` (404 or 400). The tests check both values.
- `GET /api/brandsList` returns the same brand name more than once with different IDs.

## Postman

Import `postman/E-Commerce_API.postman_collection.json` into Postman to send the same requests by hand. The base URL is the collection variable `baseUrl`.

## Next steps

- Add tests for invalid account data and for searching a keyword that does not exist (TC-API-007 and TC-API-010).
- Add a login test with a valid account created through the API.
- Validate responses against a JSON schema.
